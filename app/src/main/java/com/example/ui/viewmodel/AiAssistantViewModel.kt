package com.example.ui.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.repository.AiConversationRepository
import com.example.data.repository.AiErrorKind
import com.example.data.repository.AiServiceException
import com.example.data.repository.AnswerAndSimilarResult
import com.example.data.repository.GeneratedCard
import com.example.data.repository.SuggestedAnswer
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.json.JSONException
import java.net.ConnectException
import java.net.NoRouteToHostException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

private const val TAG = "AiAssistantVM"

enum class AiToolMode(val label: String, val shortDesc: String, val hint: String) {
    ANSWERS_SIMILAR("Answers & Similar", "Sample replies plus related questions", "Paste any question for answer ideas"),
    GENERATE("Topic Deck", "Type any topic and pick how many questions", "e.g., trust, travel dreams, starting a business"),
    FOLLOW_UPS("Follow-Ups", "Deeper next questions to keep going", "Paste a question you just asked"),
    STARTERS("Starters", "Easy warm openers for any hangout", "e.g., dinner with new coworkers"),
    RESCUE("Talk Rescue", "Save a quiet or awkward moment", "e.g., we ran out of things to say on a date"),
    REWRITE("Rewrite", "Change a question's mood in one tap", "Paste any question to reshape it"),
    EXPAND("Expand Topic", "Break one big topic into fun angles", "e.g., money habits in marriage"),
    SCENARIO("Scenario", "Create a real-life story to debate", "e.g., a friend won't pay back rent money"),
    CHALLENGE("Challenge", "Build a custom multi-day talk plan", "e.g., 5 days to reconnect with my brother")
}

enum class RewriteTone(val label: String) {
    FUNNIER("Funnier"),
    DEEPER("Deeper"),
    ROMANTIC("Romantic"),
    DIRECT("Direct"),
    CHALLENGING("Bolder")
}

enum class DeckAiPanel {
    NONE,
    ANSWERS,
    RELATED
}

data class DeckQuestionAiState(
    val activePanel: DeckAiPanel = DeckAiPanel.NONE,
    val answersLoading: Boolean = false,
    val answers: List<SuggestedAnswer> = emptyList(),
    val answersError: String? = null,
    val relatedLoading: Boolean = false,
    val related: List<GeneratedCard> = emptyList(),
    val relatedError: String? = null
)

data class MoreQuestionsState(
    val isLoading: Boolean = false,
    val error: String? = null
)

data class PendingAutoDeck(
    val id: Long,
    val topicTitle: String,
    val moodLabel: String,
    val cards: List<GeneratedCard>
)

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class StreamingText(val text: String) : AiUiState
    data class TextResult(val text: String) : AiUiState
    data class CardsResult(
        val topicTitle: String,
        val cards: List<GeneratedCard>
    ) : AiUiState
    data class AnswersAndSimilarResult(
        val question: String,
        val data: AnswerAndSimilarResult
    ) : AiUiState
    data class Error(val message: String) : AiUiState
}

class AiAssistantViewModel(
    private val aiRepo: AiConversationRepository = AiConversationRepository()
) : ViewModel() {

    class Factory(private val appContext: Context) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AiAssistantViewModel(AiConversationRepository(appContext.applicationContext)) as T
        }
    }

    private val _uiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val uiState: StateFlow<AiUiState> = _uiState.asStateFlow()

    private val _pendingAutoDeck = MutableStateFlow<PendingAutoDeck?>(null)
    val pendingAutoDeck: StateFlow<PendingAutoDeck?> = _pendingAutoDeck.asStateFlow()

    private val _deckQuestionAiStates = MutableStateFlow<Map<String, DeckQuestionAiState>>(emptyMap())
    val deckQuestionAiStates: StateFlow<Map<String, DeckQuestionAiState>> = _deckQuestionAiStates.asStateFlow()

    private val _moreQuestionsState = MutableStateFlow(MoreQuestionsState())
    val moreQuestionsState: StateFlow<MoreQuestionsState> = _moreQuestionsState.asStateFlow()

    fun consumePendingAutoDeck() {
        _pendingAutoDeck.value = null
    }

    fun clearMoreQuestionsError() {
        _moreQuestionsState.update { it.copy(error = null) }
    }

    fun runTool(
        mode: AiToolMode,
        input: String,
        partnerLabel: String,
        moodLabel: String,
        rewriteTone: RewriteTone,
        questionCount: Int = 5
    ) {
        val cleanInput = input.trim().ifBlank {
            when (mode) {
                AiToolMode.ANSWERS_SIMILAR -> "What small thing makes you feel loved right away?"
                AiToolMode.GENERATE -> "meaningful weekend talks"
                AiToolMode.FOLLOW_UPS -> "What makes you feel truly happy lately?"
                AiToolMode.STARTERS -> "relaxed evening with friends"
                AiToolMode.RESCUE -> "quiet dinner with a new friend"
                AiToolMode.REWRITE -> "What do you want most from your future?"
                AiToolMode.EXPAND -> "trust and honesty"
                AiToolMode.SCENARIO -> "disagreement about spending money"
                AiToolMode.CHALLENGE -> "5-day closer talks"
            }
        }

        viewModelScope.launch {
            _uiState.value = AiUiState.Loading
            try {
                when (mode) {
                    AiToolMode.ANSWERS_SIMILAR -> {
                        val result = aiRepo.suggestAnswersAndSimilar(
                            question = cleanInput,
                            partnerLabel = partnerLabel,
                            moodLabel = moodLabel
                        )
                        if (result.suggestedAnswers.isEmpty() && result.similarQuestions.isEmpty()) {
                            _uiState.value = AiUiState.Error("No ideas came back. Please try again.")
                        } else {
                            _uiState.value = AiUiState.AnswersAndSimilarResult(cleanInput, result)
                        }
                    }
                    AiToolMode.GENERATE, AiToolMode.FOLLOW_UPS, AiToolMode.STARTERS -> {
                        val safeCount = questionCount.coerceIn(1, 15)
                        val prompt = when (mode) {
                            AiToolMode.GENERATE ->
                                "Create $safeCount original, non-repeating, simple-English open questions about '$cleanInput' for $partnerLabel with a $moodLabel mood."
                            AiToolMode.FOLLOW_UPS ->
                                "Someone just asked: '$cleanInput'. Give $safeCount natural, warm follow-up questions in very simple English for $partnerLabel ($moodLabel mood)."
                            else ->
                                "Give $safeCount easy, warm conversation starters for '$cleanInput' with $partnerLabel ($moodLabel mood). Use simple English."
                        }
                        val cards = aiRepo.generateCards(prompt, count = safeCount)
                        if (cards.isEmpty()) {
                            _uiState.value = AiUiState.Error("No cards came back. Please try again.")
                        } else {
                            _uiState.value = AiUiState.CardsResult(
                                topicTitle = cleanInput,
                                cards = cards
                            )
                            if (mode == AiToolMode.GENERATE) {
                                _pendingAutoDeck.value = PendingAutoDeck(
                                    id = System.nanoTime(),
                                    topicTitle = cleanInput,
                                    moodLabel = moodLabel,
                                    cards = cards
                                )
                            }
                        }
                    }

                    AiToolMode.RESCUE, AiToolMode.REWRITE, AiToolMode.EXPAND, AiToolMode.SCENARIO, AiToolMode.CHALLENGE -> {
                        val prompt = when (mode) {
                            AiToolMode.RESCUE ->
                                "This talk feels awkward or stuck: '$cleanInput'. Partner: $partnerLabel. Give 3 short, friendly, natural lines in simplest English to restart the chat warmly."
                            AiToolMode.REWRITE ->
                                "Rewrite this question to sound ${rewriteTone.label}: '$cleanInput'. Show 3 short versions in simplest English, each with one short follow-up."
                            AiToolMode.EXPAND ->
                                "Break the topic '$cleanInput' into 4 simple sub-topics. Under each sub-topic, add 1 easy open question for $partnerLabel ($moodLabel mood)."
                            AiToolMode.SCENARIO ->
                                "Write one realistic, respectful life scenario about '$cleanInput' in simplest English. Include: 1) Short story (2-3 sentences), 2) Main Question, 3) 2 Follow-up questions, 4) 2 Different Sides."
                            AiToolMode.CHALLENGE ->
                                "Create a simple 5-day conversation challenge for '$cleanInput' with $partnerLabel. Give Day 1 to Day 5 with one easy action or question each day."
                            else -> cleanInput
                        }
                        val full = aiRepo.streamText(prompt) { chunk ->
                            _uiState.value = AiUiState.StreamingText(chunk)
                        }
                        if (full.isBlank()) {
                            _uiState.value = AiUiState.Error("AI returned an empty answer. Please try again.")
                        } else {
                            _uiState.value = AiUiState.TextResult(full)
                        }
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI request timed out", e)
                _uiState.value = AiUiState.Error(mapAiErrorMessage(e))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI request failed", e)
                _uiState.value = AiUiState.Error(mapAiErrorMessage(e))
            }
        }
    }

    fun toggleSuggestAnswers(
        questionId: String,
        questionText: String,
        partnerLabel: String,
        moodLabel: String,
        forceReload: Boolean = false
    ) {
        val current = _deckQuestionAiStates.value[questionId] ?: DeckQuestionAiState()
        if (!forceReload && current.activePanel == DeckAiPanel.ANSWERS) {
            _deckQuestionAiStates.update {
                it + (questionId to current.copy(activePanel = DeckAiPanel.NONE))
            }
            return
        }
        val shouldFetch = forceReload || (current.answers.isEmpty() && !current.answersLoading)
        _deckQuestionAiStates.update {
            it + (questionId to current.copy(
                activePanel = DeckAiPanel.ANSWERS,
                answersLoading = if (shouldFetch) true else current.answersLoading,
                answersError = if (shouldFetch) null else current.answersError
            ))
        }
        if (!shouldFetch) return

        viewModelScope.launch {
            try {
                val list = aiRepo.suggestAnswersOnly(questionText, partnerLabel, moodLabel)
                _deckQuestionAiStates.update { map ->
                    val latest = map[questionId] ?: DeckQuestionAiState(activePanel = DeckAiPanel.ANSWERS)
                    map + (questionId to latest.copy(
                        answersLoading = false,
                        answers = list,
                        answersError = if (list.isEmpty()) "No answer ideas came back. Tap Retry." else null
                    ))
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Suggest answers timed out", e)
                _deckQuestionAiStates.update { map ->
                    val latest = map[questionId] ?: DeckQuestionAiState(activePanel = DeckAiPanel.ANSWERS)
                    map + (questionId to latest.copy(
                        answersLoading = false,
                        answersError = mapAiErrorMessage(e)
                    ))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Suggest answers failed", e)
                _deckQuestionAiStates.update { map ->
                    val latest = map[questionId] ?: DeckQuestionAiState(activePanel = DeckAiPanel.ANSWERS)
                    map + (questionId to latest.copy(
                        answersLoading = false,
                        answersError = mapAiErrorMessage(e)
                    ))
                }
            }
        }
    }

    fun toggleRelatedQuestions(
        questionId: String,
        questionText: String,
        partnerLabel: String,
        moodLabel: String,
        forceReload: Boolean = false
    ) {
        val current = _deckQuestionAiStates.value[questionId] ?: DeckQuestionAiState()
        if (!forceReload && current.activePanel == DeckAiPanel.RELATED) {
            _deckQuestionAiStates.update {
                it + (questionId to current.copy(activePanel = DeckAiPanel.NONE))
            }
            return
        }
        val shouldFetch = forceReload || (current.related.isEmpty() && !current.relatedLoading)
        _deckQuestionAiStates.update {
            it + (questionId to current.copy(
                activePanel = DeckAiPanel.RELATED,
                relatedLoading = if (shouldFetch) true else current.relatedLoading,
                relatedError = if (shouldFetch) null else current.relatedError
            ))
        }
        if (!shouldFetch) return

        viewModelScope.launch {
            try {
                val list = aiRepo.generateRelatedQuestions(questionText, partnerLabel, moodLabel, count = 4)
                _deckQuestionAiStates.update { map ->
                    val latest = map[questionId] ?: DeckQuestionAiState(activePanel = DeckAiPanel.RELATED)
                    map + (questionId to latest.copy(
                        relatedLoading = false,
                        related = list,
                        relatedError = if (list.isEmpty()) "No related questions came back. Tap Retry." else null
                    ))
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Related questions timed out", e)
                _deckQuestionAiStates.update { map ->
                    val latest = map[questionId] ?: DeckQuestionAiState(activePanel = DeckAiPanel.RELATED)
                    map + (questionId to latest.copy(
                        relatedLoading = false,
                        relatedError = mapAiErrorMessage(e)
                    ))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Related questions failed", e)
                _deckQuestionAiStates.update { map ->
                    val latest = map[questionId] ?: DeckQuestionAiState(activePanel = DeckAiPanel.RELATED)
                    map + (questionId to latest.copy(
                        relatedLoading = false,
                        relatedError = mapAiErrorMessage(e)
                    ))
                }
            }
        }
    }

    fun generateMoreForDeck(
        deckTitle: String,
        partnerLabel: String,
        moodLabel: String,
        existingQuestions: List<String>,
        count: Int,
        onCardsReady: (List<GeneratedCard>) -> Unit
    ) {
        val safeCount = count.coerceIn(1, 15)
        val avoidList = existingQuestions.takeLast(12).joinToString(" | ")
        viewModelScope.launch {
            _moreQuestionsState.value = MoreQuestionsState(isLoading = true, error = null)
            try {
                val prompt = "Create $safeCount brand-new, original, open-ended questions in simplest everyday English " +
                    "for the deck topic '$deckTitle' (talking with $partnerLabel, mood: $moodLabel). " +
                    if (avoidList.isNotBlank()) "Do NOT repeat or closely copy these already-asked questions: $avoidList." else ""
                val cards = aiRepo.generateCards(prompt, count = safeCount)
                if (cards.isEmpty()) {
                    _moreQuestionsState.value = MoreQuestionsState(
                        isLoading = false,
                        error = "No new questions came back. Please try again."
                    )
                } else {
                    _moreQuestionsState.value = MoreQuestionsState(isLoading = false, error = null)
                    onCardsReady(cards)
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Generate more timed out", e)
                _moreQuestionsState.value = MoreQuestionsState(
                    isLoading = false,
                    error = mapAiErrorMessage(e)
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Generate more failed", e)
                _moreQuestionsState.value = MoreQuestionsState(
                    isLoading = false,
                    error = mapAiErrorMessage(e)
                )
            }
        }
    }

    fun clearResult() {
        _uiState.value = AiUiState.Idle
    }
}

internal fun mapAiErrorMessage(e: Exception): String {
    val raw = e.message.orEmpty().lowercase()

    if (e is AiServiceException) {
        return when (e.kind) {
            AiErrorKind.NOT_INITIALIZED ->
                "AI Helper is not ready on this device right now. Restart the app and try again — all built-in TalkDeck decks still work offline."
            AiErrorKind.EMPTY_RESPONSE ->
                "The AI returned an empty answer. Please tap Retry to try again."
        }
    }

    if (e is IllegalStateException && ("firebaseapp" in raw || "not initialized" in raw)) {
        return "AI Helper is not ready on this device right now. Restart the app and try again — all built-in TalkDeck decks still work offline."
    }

    if (e is TimeoutCancellationException || e is RequestTimeoutException || e is SocketTimeoutException || "timed out" in raw || "timeout" in raw) {
        return "AI Helper took too long to respond. Please check your internet connection and try again."
    }

    val causeChain = generateSequence<Throwable>(e) { it.cause }.toList()
    if (causeChain.any { it is UnknownHostException || it is ConnectException || it is NoRouteToHostException } ||
        "unable to resolve host" in raw || "failed to connect" in raw || "network is unreachable" in raw
    ) {
        return "No internet connection. Connect to the internet to use AI Helper — all built-in TalkDeck decks still work offline."
    }

    if (e is QuotaExceededException || "429" in raw || "quota" in raw || "resource_exhausted" in raw || "too many requests" in raw) {
        return "AI Helper is temporarily busy (usage limit reached). Please wait a moment and try again."
    }

    if ("app check" in raw || "403" in raw || "401" in raw || "unauthenticated" in raw || "permission_denied" in raw) {
        return "AI Helper could not verify access right now. Make sure the app is up to date and try again."
    }

    if (e is ServerException || "503" in raw || "504" in raw || "unavailable" in raw || "overloaded" in raw) {
        return "The AI service is temporarily unavailable. Please try again shortly — all built-in decks still work offline."
    }

    if (e is JSONException) {
        return "The AI reply could not be read properly. Please try again."
    }

    return "Could not reach AI Helper right now. Check your internet and try again — all built-in TalkDeck decks still work offline."
}
