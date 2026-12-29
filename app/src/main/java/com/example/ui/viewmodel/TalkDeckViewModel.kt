package com.example.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.ChallengeProgressEntity
import com.example.data.local.CollectionEntity
import com.example.data.local.CollectionItemEntity
import com.example.data.local.HistoryEntryEntity
import com.example.data.local.QuestionStateEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.UserPreferences
import com.example.data.model.BadgeInfo
import com.example.data.model.Category
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.Partner
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType
import com.example.data.model.ScenarioItem
import com.example.data.repository.TalkDeckRepository
import com.example.data.seed.SeedCategoriesAndMeta
import com.example.ui.theme.TextSizeOption
import com.example.util.AmbientSound
import com.example.util.AudioHelper
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DeckState(
    val title: String = "TalkDeck",
    val questions: List<QuestionItem> = emptyList(),
    val currentIndex: Int = 0,
    val followUpRevealed: Boolean = false,
    val lastQuestionIds: List<String> = emptyList(),
    val isFinished: Boolean = false
) {
    val currentQuestion: QuestionItem? get() = questions.getOrNull(currentIndex)
    val isLastCard: Boolean get() = questions.isNotEmpty() && currentIndex >= questions.lastIndex
}

data class TopicListState(
    val title: String = "Topic",
    val questions: List<QuestionItem> = emptyList(),
    val isAiGenerated: Boolean = false
)

data class TimerState(
    val totalSeconds: Int = 60,
    val remainingSeconds: Int = 60,
    val isRunning: Boolean = false
)

data class TalkDeckSnapshot(
    val prefs: UserPreferences = UserPreferences(),
    val categories: List<Category> = SeedCategoriesAndMeta.categories,
    val questions: List<QuestionItem> = emptyList(),
    val scenarios: List<ScenarioItem> = emptyList(),
    val questionStates: Map<String, QuestionStateEntity> = emptyMap(),
    val collections: List<CollectionEntity> = emptyList(),
    val collectionItems: List<CollectionItemEntity> = emptyList(),
    val history: List<HistoryEntryEntity> = emptyList(),
    val challengeProgress: Map<String, ChallengeProgressEntity> = emptyMap(),
    val quizResults: Map<String, QuizResultEntity> = emptyMap()
) {
    val savedQuestions: List<QuestionItem>
        get() = questions.filter { questionStates[it.id]?.isSaved == true }

    val discussedCount: Int
        get() = questionStates.values.count { it.isDiscussed }

    val customQuestions: List<QuestionItem>
        get() = questions.filter { it.isCustom }

    val customCategories: List<Category>
        get() = categories.filter { it.isCustom }

    val customScenarios: List<ScenarioItem>
        get() = scenarios.filter { it.isCustom }

    val badges: List<BadgeInfo>
        get() = SeedCategoriesAndMeta.badgeRules.map {
            BadgeInfo(
                id = it.id,
                title = it.title,
                description = it.description,
                pointsNeeded = it.pointsNeeded,
                isEarned = prefs.points >= it.pointsNeeded
            )
        }
}

class TalkDeckViewModel(
    private val repo: TalkDeckRepository,
    val audioHelper: AudioHelper
) : ViewModel() {

    private val group1 = combine(
        repo.preferences,
        repo.allCategories,
        repo.allQuestions,
        repo.allScenarios,
        repo.questionStates
    ) { prefs, cats, qs, scs, states ->
        Partial1(prefs, cats, qs, scs, states.associateBy { it.questionId })
    }

    private val group2 = combine(
        repo.collections,
        repo.collectionItems,
        repo.history,
        repo.challengeProgress,
        repo.quizResults
    ) { cols, colItems, hist, chProg, quizzes ->
        Partial2(
            cols,
            colItems,
            hist,
            chProg.associateBy { it.challengeId },
            quizzes.associateBy { it.quizId }
        )
    }

    val snapshot: StateFlow<TalkDeckSnapshot> = combine(group1, group2) { g1, g2 ->
        TalkDeckSnapshot(
            prefs = g1.prefs,
            categories = g1.cats,
            questions = g1.qs,
            scenarios = g1.scs,
            questionStates = g1.states,
            collections = g2.cols,
            collectionItems = g2.colItems,
            history = g2.hist,
            challengeProgress = g2.chProg,
            quizResults = g2.quizzes
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TalkDeckSnapshot(
            categories = repo.builtInCategories,
            questions = repo.builtInQuestions,
            scenarios = repo.builtInScenarios
        )
    )

    private val _deckState = MutableStateFlow(
        DeckState(
            title = "Featured Deck",
            questions = repo.builtInQuestions.shuffled()
        )
    )
    val deckState: StateFlow<DeckState> = _deckState.asStateFlow()

    private val _topicListState = MutableStateFlow(TopicListState())
    val topicListState: StateFlow<TopicListState> = _topicListState.asStateFlow()

    private val _timerState = MutableStateFlow(TimerState())
    val timerState: StateFlow<TimerState> = _timerState.asStateFlow()
    private var timerJob: Job? = null

    private val _aiPrefillQuestion = MutableStateFlow("")
    val aiPrefillQuestion: StateFlow<String> = _aiPrefillQuestion.asStateFlow()

    val couplesPrompts = repo.couplesPrompts
    val groupGamePrompts = repo.groupGamePrompts
    val quizzes = repo.quizzes
    val challenges = repo.challenges

    init {
        viewModelScope.launch {
            repo.ensureStarterCollections()
        }
    }

    fun questionOfTheDay(): QuestionItem = repo.questionOfTheDay(snapshot.value.questions)
    fun topicOfTheDay(): Category = repo.topicOfTheDay()

    fun openDeck(title: String, list: List<QuestionItem>, startQuestionId: String? = null) {
        val safeList = if (list.isNotEmpty()) list else snapshot.value.questions
        val startIndex = if (startQuestionId != null) {
            safeList.indexOfFirst { it.id == startQuestionId }.coerceAtLeast(0)
        } else 0
        val current = safeList.getOrNull(startIndex)
        _deckState.value = DeckState(
            title = title,
            questions = safeList,
            currentIndex = startIndex,
            followUpRevealed = false,
            lastQuestionIds = listOfNotNull(current?.id),
            isFinished = false
        )
        if (current != null) {
            viewModelScope.launch { repo.markViewed(current) }
        }
    }

    fun openTopicList(title: String, questions: List<QuestionItem>, isAiGenerated: Boolean = false) {
        _topicListState.value = TopicListState(
            title = title,
            questions = questions,
            isAiGenerated = isAiGenerated
        )
    }

    fun appendQuestionsToTopicList(newQuestions: List<QuestionItem>) {
        if (newQuestions.isEmpty()) return
        _topicListState.update { it.copy(questions = it.questions + newQuestions) }
    }

    fun openFilteredRandom(
        categoryId: String? = null,
        mood: Mood? = null,
        partner: Partner? = null,
        type: QuestionType? = null,
        depth: DepthLevel? = null,
        title: String = "Random Mix"
    ): Boolean {
        val filtered = filterQuestions(categoryId, mood, partner, type, depth)
        if (filtered.isEmpty()) return false
        val shuffled = filtered.shuffled()
        openDeck(title, shuffled)
        return true
    }

    fun filterQuestions(
        categoryId: String? = null,
        mood: Mood? = null,
        partner: Partner? = null,
        type: QuestionType? = null,
        depth: DepthLevel? = null,
        subCategoryId: String? = null,
        query: String = ""
    ): List<QuestionItem> {
        val qLower = query.trim().lowercase()
        val cats = snapshot.value.categories.associateBy { it.id }
        return snapshot.value.questions.filter { item ->
            val matchCat = categoryId == null || item.categoryId == categoryId
            val matchSub = subCategoryId == null || item.subCategoryId == subCategoryId
            val matchMood = mood == null || item.mood == mood
            val matchPartner = partner == null || partner == Partner.ANYONE ||
                item.partners.contains(partner) || item.partners.contains(Partner.ANYONE)
            val matchType = type == null || item.type == type
            val matchDepth = depth == null || item.depth == depth
            val catName = cats[item.categoryId]?.name.orEmpty().lowercase()
            val matchQuery = qLower.isEmpty() ||
                item.text.lowercase().contains(qLower) ||
                item.followUp.lowercase().contains(qLower) ||
                item.topic.lowercase().contains(qLower) ||
                item.subCategoryId.lowercase().contains(qLower) ||
                catName.contains(qLower) ||
                item.tags.any { it.lowercase().contains(qLower) }
            matchCat && matchSub && matchMood && matchPartner && matchType && matchDepth && matchQuery
        }
    }

    fun pickRandomQuestionNonRepeat(
        categoryId: String? = null,
        mood: Mood? = null,
        excludeIds: Set<String> = emptySet()
    ): QuestionItem {
        val pool = filterQuestions(categoryId = categoryId, mood = mood).ifEmpty { snapshot.value.questions }
        val fresh = pool.filter { it.id !in excludeIds }
        return (if (fresh.isNotEmpty()) fresh else pool).random()
    }

    fun nextCard() {
        val current = _deckState.value
        if (current.questions.isEmpty()) return
        if (current.isFinished) return
        if (current.currentIndex >= current.questions.lastIndex) {
            audioHelper.stopSpeaking()
            audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled, strong = true)
            _deckState.update { it.copy(isFinished = true, followUpRevealed = false) }
            return
        }
        moveToDeckIndex(current.currentIndex + 1)
    }

    fun prevCard() {
        val current = _deckState.value
        if (current.questions.isEmpty()) return
        if (current.isFinished) {
            audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled)
            _deckState.update { it.copy(isFinished = false) }
            return
        }
        val prevIndex = (current.currentIndex - 1).coerceAtLeast(0)
        moveToDeckIndex(prevIndex)
    }

    fun restartDeck() {
        if (_deckState.value.questions.isEmpty()) return
        moveToDeckIndex(0)
    }

    fun appendQuestionsToDeck(newQuestions: List<QuestionItem>) {
        if (newQuestions.isEmpty()) return
        val oldSize = _deckState.value.questions.size
        val firstNew = newQuestions.first()
        audioHelper.stopSpeaking()
        audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled, strong = true)
        _deckState.update {
            it.copy(
                questions = it.questions + newQuestions,
                currentIndex = oldSize,
                followUpRevealed = false,
                isFinished = false,
                lastQuestionIds = (it.lastQuestionIds + firstNew.id).takeLast(12)
            )
        }
        viewModelScope.launch { repo.markViewed(firstNew) }
    }

    fun randomCardInDeck() {
        val current = _deckState.value
        if (current.questions.size <= 1) return
        val recent = current.lastQuestionIds.takeLast(minOf(6, current.questions.size - 1)).toSet()
        val candidates = current.questions.mapIndexed { idx, q -> idx to q }
            .filter { it.second.id !in recent && it.first != current.currentIndex }
        val pick = if (candidates.isNotEmpty()) candidates.random().first else {
            ((current.currentIndex + 1) until (current.currentIndex + current.questions.size))
                .map { it % current.questions.size }.random()
        }
        moveToDeckIndex(pick)
    }

    fun moveToDeckIndex(index: Int) {
        val st = _deckState.value
        val safe = index.coerceIn(0, (st.questions.size - 1).coerceAtLeast(0))
        val q = st.questions.getOrNull(safe)
        audioHelper.stopSpeaking()
        audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled)
        _deckState.update {
            it.copy(
                currentIndex = safe,
                followUpRevealed = false,
                isFinished = false,
                lastQuestionIds = (it.lastQuestionIds + listOfNotNull(q?.id)).takeLast(12)
            )
        }
        if (q != null) {
            viewModelScope.launch { repo.markViewed(q) }
        }
    }

    fun toggleFollowUp() {
        audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled)
        _deckState.update { it.copy(followUpRevealed = !it.followUpRevealed) }
    }

    fun relatedQuestions(item: QuestionItem): List<QuestionItem> {
        return snapshot.value.questions
            .filter { it.id != item.id && (it.categoryId == item.categoryId || it.mood == item.mood) }
            .sortedByDescending {
                (if (it.categoryId == item.categoryId) 2 else 0) +
                    (if (it.subCategoryId == item.subCategoryId) 2 else 0) +
                    (if (it.mood == item.mood) 1 else 0)
            }
            .take(5)
    }

    fun recommendedQuestions(): List<QuestionItem> {
        val partner = snapshot.value.prefs.defaultPartner
        val states = snapshot.value.questionStates
        return snapshot.value.questions
            .sortedByDescending { q ->
                var score = q.popularity
                if (partner != Partner.ANYONE && q.partners.contains(partner)) score += 25
                if (states[q.id]?.isDiscussed == true) score -= 40
                if (q.isNew) score += 10
                score
            }
            .take(10)
    }

    fun sendQuestionToAi(text: String) {
        _aiPrefillQuestion.value = text
    }

    fun consumeAiPrefill() {
        _aiPrefillQuestion.value = ""
    }

    // Actions
    fun toggleSave(questionId: String) {
        audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled)
        viewModelScope.launch { repo.toggleSaveQuestion(questionId) }
    }

    fun toggleDiscussed(questionId: String) {
        audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled, strong = true)
        viewModelScope.launch { repo.toggleDiscussed(questionId) }
    }

    fun saveNote(questionId: String, note: String) {
        viewModelScope.launch { repo.saveQuestionNote(questionId, note) }
    }

    fun clearHistory() {
        viewModelScope.launch { repo.clearHistory() }
    }

    fun createCollection(name: String, description: String) {
        if (name.isBlank()) return
        viewModelScope.launch { repo.createCollection(name, description) }
    }

    fun renameCollection(collection: CollectionEntity, name: String, description: String) {
        viewModelScope.launch { repo.renameCollection(collection, name, description) }
    }

    fun deleteCollection(collectionId: String) {
        viewModelScope.launch { repo.deleteCollection(collectionId) }
    }

    fun addToCollection(collectionId: String, questionId: String, note: String = "") {
        viewModelScope.launch { repo.addToCollection(collectionId, questionId, note) }
    }

    fun removeFromCollection(collectionId: String, questionId: String) {
        viewModelScope.launch { repo.removeFromCollection(collectionId, questionId) }
    }

    fun saveCustomCategory(id: String?, name: String, description: String) {
        if (name.isBlank()) return
        viewModelScope.launch { repo.saveCustomCategory(id, name, description) }
    }

    fun deleteCustomCategory(id: String) {
        viewModelScope.launch { repo.deleteCustomCategory(id) }
    }

    fun saveCustomQuestion(
        id: String?,
        text: String,
        followUp: String,
        categoryId: String,
        topic: String,
        mood: Mood,
        type: QuestionType,
        depth: DepthLevel
    ) {
        if (text.isBlank()) return
        viewModelScope.launch {
            repo.saveCustomQuestion(id, text, followUp, categoryId, topic, mood, type, depth)
        }
    }

    fun deleteCustomQuestion(id: String) {
        viewModelScope.launch { repo.deleteCustomQuestion(id) }
    }

    fun saveCustomScenario(
        id: String?,
        title: String,
        area: String,
        description: String,
        mainQuestion: String,
        followUps: List<String>,
        perspectives: List<String>,
        mood: Mood
    ) {
        if (title.isBlank() || mainQuestion.isBlank()) return
        viewModelScope.launch {
            repo.saveCustomScenario(id, title, area, description, mainQuestion, followUps, perspectives, mood)
        }
    }

    fun deleteCustomScenario(id: String) {
        viewModelScope.launch { repo.deleteCustomScenario(id) }
    }

    fun completeChallengeStep(challengeId: String, totalDays: Int, rewardPoints: Int) {
        audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled, strong = true)
        viewModelScope.launch { repo.completeChallengeStep(challengeId, totalDays, rewardPoints) }
    }

    fun resetChallenge(challengeId: String) {
        viewModelScope.launch { repo.resetChallenge(challengeId) }
    }

    fun saveQuizResult(quizId: String, traitKey: String, title: String) {
        viewModelScope.launch { repo.saveQuizResult(quizId, traitKey, title) }
    }

    // Preferences
    fun setDarkMode(enabled: Boolean) = viewModelScope.launch { repo.setDarkMode(enabled) }
    fun setTextSize(option: TextSizeOption) = viewModelScope.launch { repo.setTextSize(option) }
    fun setHaptics(enabled: Boolean) = viewModelScope.launch { repo.setHapticsEnabled(enabled) }
    fun setDailyReminder(enabled: Boolean) = viewModelScope.launch { repo.setDailyReminder(enabled) }
    fun setTtsSpeed(speed: Float) = viewModelScope.launch { repo.setTtsSpeed(speed) }
    fun setDefaultPartner(partner: Partner) = viewModelScope.launch { repo.setDefaultPartner(partner) }
    fun setDisplayName(name: String) = viewModelScope.launch { repo.setDisplayName(name) }
    fun setFocusCardMode(enabled: Boolean) = viewModelScope.launch { repo.setFocusCardMode(enabled) }
    fun setDailyGoal(goal: Int) = viewModelScope.launch { repo.setDailyGoal(goal) }
    fun setGroupPlayers(players: List<String>) = viewModelScope.launch { repo.setGroupPlayers(players) }

    // Audio & Timer
    fun speakText(text: String) {
        if (audioHelper.isSpeaking.value) {
            audioHelper.stopSpeaking()
        } else {
            audioHelper.speak(text, snapshot.value.prefs.ttsSpeed)
        }
    }

    fun setAmbientSound(sound: AmbientSound) {
        audioHelper.setAmbientSound(sound)
    }

    fun setTimerDuration(seconds: Int) {
        timerJob?.cancel()
        _timerState.value = TimerState(totalSeconds = seconds, remainingSeconds = seconds, isRunning = false)
    }

    fun toggleTimer() {
        val current = _timerState.value
        if (current.isRunning) {
            timerJob?.cancel()
            _timerState.update { it.copy(isRunning = false) }
        } else {
            if (current.remainingSeconds <= 0) {
                _timerState.update { it.copy(remainingSeconds = it.totalSeconds) }
            }
            _timerState.update { it.copy(isRunning = true) }
            timerJob = viewModelScope.launch {
                while (_timerState.value.remainingSeconds > 0 && _timerState.value.isRunning) {
                    delay(1_000L)
                    _timerState.update { st ->
                        val next = (st.remainingSeconds - 1).coerceAtLeast(0)
                        st.copy(remainingSeconds = next, isRunning = next > 0)
                    }
                }
                if (_timerState.value.remainingSeconds == 0) {
                    audioHelper.hapticClick(snapshot.value.prefs.hapticsEnabled, strong = true)
                }
            }
        }
    }

    fun resetTimer() {
        timerJob?.cancel()
        _timerState.update { it.copy(remainingSeconds = it.totalSeconds, isRunning = false) }
    }

    // Backup
    suspend fun exportBackupJson(): String = repo.exportBackupJson()
    suspend fun importBackupJson(json: String): Int = repo.importBackupJson(json)

    override fun onCleared() {
        timerJob?.cancel()
        audioHelper.release()
        super.onCleared()
    }

    private data class Partial1(
        val prefs: UserPreferences,
        val cats: List<Category>,
        val qs: List<QuestionItem>,
        val scs: List<ScenarioItem>,
        val states: Map<String, QuestionStateEntity>
    )

    private data class Partial2(
        val cols: List<CollectionEntity>,
        val colItems: List<CollectionItemEntity>,
        val hist: List<HistoryEntryEntity>,
        val chProg: Map<String, ChallengeProgressEntity>,
        val quizzes: Map<String, QuizResultEntity>
    )

    class Factory(
        private val repo: TalkDeckRepository,
        private val context: Context
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return TalkDeckViewModel(repo, AudioHelper(context.applicationContext)) as T
        }
    }
}
