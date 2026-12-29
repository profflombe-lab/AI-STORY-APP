package com.example.data.repository

import com.example.data.local.ChallengeProgressEntity
import com.example.data.local.CollectionEntity
import com.example.data.local.CollectionItemEntity
import com.example.data.local.CustomCategoryEntity
import com.example.data.local.CustomQuestionEntity
import com.example.data.local.CustomScenarioEntity
import com.example.data.local.HistoryEntryEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.QuestionStateEntity
import com.example.data.local.QuizResultEntity
import com.example.data.local.TalkDeckDao
import com.example.data.local.UserPreferences
import com.example.data.model.Category
import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.Partner
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType
import com.example.data.model.ScenarioItem
import com.example.data.seed.SeedCategoriesAndMeta
import com.example.data.seed.SeedCouplesAndGames
import com.example.data.seed.SeedQuestionsExtra
import com.example.data.seed.SeedQuestionsOffline
import com.example.data.seed.SeedQuestionsPart1
import com.example.data.seed.SeedQuestionsPart2
import com.example.data.seed.SeedScenarios
import com.example.data.seed.bulk.BulkBoldIntimacy
import com.example.data.seed.bulk.BulkFaithAndNight
import com.example.data.seed.bulk.BulkGrowthAndFriends
import com.example.data.seed.bulk.BulkMoneyAndFamily
import com.example.data.seed.bulk.BulkRelationships
import com.example.data.seed.bulk.BulkTeasingTruth
import com.example.data.seed.bulk.BulkTechAndFun
import com.example.data.seed.bulk.BulkTravelAndCreate
import com.example.data.seed.bulk.BulkWisdomUnderstanding
import com.example.ui.theme.TealWave
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.UUID

class TalkDeckRepository(
    private val dao: TalkDeckDao,
    private val prefs: PreferencesManager
) {
    val builtInQuestions: List<QuestionItem> =
        SeedQuestionsPart1.questions +
            SeedQuestionsPart2.questions +
            SeedQuestionsExtra.questions +
        SeedQuestionsOffline.questions +
            BulkRelationships.questions +
            BulkGrowthAndFriends.growthQuestions +
            BulkGrowthAndFriends.friendshipQuestions +
            BulkMoneyAndFamily.moneyQuestions +
            BulkMoneyAndFamily.familyQuestions +
            BulkTechAndFun.techQuestions +
            BulkTechAndFun.funQuestions +
            BulkFaithAndNight.faithQuestions +
            BulkFaithAndNight.lateNightQuestions +
            BulkTravelAndCreate.travelQuestions +
            BulkTravelAndCreate.createQuestions +
            BulkBoldIntimacy.questions +
            BulkTeasingTruth.questions +
            BulkWisdomUnderstanding.questions
    val builtInCategories: List<Category> = SeedCategoriesAndMeta.categories
    val builtInScenarios: List<ScenarioItem> = SeedScenarios.scenarios
    val couplesPrompts = SeedCouplesAndGames.couplesPrompts
    val groupGamePrompts = SeedCouplesAndGames.groupGamePrompts
    val quizzes = SeedCouplesAndGames.quizzes
    val challenges = SeedCouplesAndGames.challenges

    val preferences: Flow<UserPreferences> = prefs.preferencesFlow
    val questionStates: Flow<List<QuestionStateEntity>> = dao.observeAllQuestionStates()
    val customCategories: Flow<List<CustomCategoryEntity>> = dao.observeCustomCategories()
    val customQuestions: Flow<List<CustomQuestionEntity>> = dao.observeCustomQuestions()
    val customScenarios: Flow<List<CustomScenarioEntity>> = dao.observeCustomScenarios()
    val collections: Flow<List<CollectionEntity>> = dao.observeCollections()
    val collectionItems: Flow<List<CollectionItemEntity>> = dao.observeAllCollectionItems()
    val history: Flow<List<HistoryEntryEntity>> = dao.observeHistory()
    val challengeProgress: Flow<List<ChallengeProgressEntity>> = dao.observeChallengeProgress()
    val quizResults: Flow<List<QuizResultEntity>> = dao.observeQuizResults()

    val allCategories: Flow<List<Category>> = customCategories.map { customList ->
        val mapped = customList.map { c ->
            Category(
                id = c.id,
                name = c.name,
                shortName = c.name.take(10),
                description = c.description.ifBlank { "Your personal topic" },
                iconKey = "folder",
                accentColor = TealWave,
                subCategories = emptyList(),
                isCustom = true
            )
        }
        builtInCategories + mapped
    }

    val allQuestions: Flow<List<QuestionItem>> = customQuestions.map { customList ->
        val mapped = customList.map { q -> q.toDomain() }
        mapped + builtInQuestions
    }

    val allScenarios: Flow<List<ScenarioItem>> = customScenarios.map { customList ->
        val mapped = customList.map { s -> s.toDomain() }
        mapped + builtInScenarios
    }

    suspend fun ensureStarterCollections() {
        val starters = SeedCategoriesAndMeta.starterCollections.map {
            CollectionEntity(
                id = it.id,
                name = it.name,
                description = it.description,
                isBuiltIn = true
            )
        }
        dao.insertCollectionsIgnore(starters)
    }

    fun getTodayKey(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return sdf.format(Date())
    }

    private fun getYesterdayKey(): String {
        val cal = Calendar.getInstance()
        cal.add(Calendar.DAY_OF_YEAR, -1)
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    fun questionOfTheDay(all: List<QuestionItem> = builtInQuestions): QuestionItem {
        val daySeed = Calendar.getInstance().get(Calendar.DAY_OF_YEAR) +
            Calendar.getInstance().get(Calendar.YEAR) * 366
        val list = if (all.isNotEmpty()) all else builtInQuestions
        return list[Math.floorMod(daySeed, list.size)]
    }

    fun topicOfTheDay(): Category {
        val daySeed = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return builtInCategories[Math.floorMod(daySeed, builtInCategories.size)]
    }

    suspend fun toggleSaveQuestion(questionId: String): Boolean {
        val existing = dao.getQuestionState(questionId)
        val newSaved = !(existing?.isSaved ?: false)
        dao.upsertQuestionState(
            (existing ?: QuestionStateEntity(questionId = questionId)).copy(
                isSaved = newSaved,
                updatedAt = System.currentTimeMillis()
            )
        )
        if (newSaved) {
            dao.upsertCollectionItem(CollectionItemEntity("col_favourites", questionId))
            prefs.addPointsAndTrackActivity(2, getTodayKey(), getYesterdayKey(), false)
        } else {
            dao.deleteCollectionItem("col_favourites", questionId)
        }
        return newSaved
    }

    suspend fun toggleDiscussed(questionId: String): Boolean {
        val existing = dao.getQuestionState(questionId)
        val newDiscussed = !(existing?.isDiscussed ?: false)
        dao.upsertQuestionState(
            (existing ?: QuestionStateEntity(questionId = questionId)).copy(
                isDiscussed = newDiscussed,
                updatedAt = System.currentTimeMillis()
            )
        )
        if (newDiscussed) {
            prefs.addPointsAndTrackActivity(10, getTodayKey(), getYesterdayKey(), countAsDiscussed = true)
        }
        return newDiscussed
    }

    suspend fun saveQuestionNote(questionId: String, note: String) {
        val existing = dao.getQuestionState(questionId)
        dao.upsertQuestionState(
            (existing ?: QuestionStateEntity(questionId = questionId)).copy(
                note = note.trim(),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun markViewed(question: QuestionItem) {
        val existing = dao.getQuestionState(question.id)
        dao.upsertQuestionState(
            (existing ?: QuestionStateEntity(questionId = question.id)).copy(
                viewCount = (existing?.viewCount ?: 0) + 1,
                lastViewedAt = System.currentTimeMillis()
            )
        )
        dao.insertHistory(
            HistoryEntryEntity(
                questionId = question.id,
                categoryId = question.categoryId,
                topic = question.topic
            )
        )
    }

    suspend fun clearHistory() {
        dao.clearHistory()
    }

    // Collections
    suspend fun createCollection(name: String, description: String): String {
        val id = "col_custom_${UUID.randomUUID().toString().take(8)}"
        dao.upsertCollection(
            CollectionEntity(
                id = id,
                name = name.trim(),
                description = description.trim(),
                isBuiltIn = false
            )
        )
        return id
    }

    suspend fun renameCollection(collection: CollectionEntity, newName: String, newDescription: String) {
        dao.updateCollection(
            collection.copy(
                name = newName.trim().ifBlank { collection.name },
                description = newDescription.trim()
            )
        )
    }

    suspend fun deleteCollection(collectionId: String) {
        dao.deleteItemsInCollection(collectionId)
        dao.deleteCollection(collectionId)
    }

    suspend fun addToCollection(collectionId: String, questionId: String, note: String = "") {
        dao.upsertCollectionItem(CollectionItemEntity(collectionId, questionId, note.trim()))
        if (collectionId == "col_favourites") {
            val existing = dao.getQuestionState(questionId)
            dao.upsertQuestionState(
                (existing ?: QuestionStateEntity(questionId = questionId)).copy(
                    isSaved = true,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun removeFromCollection(collectionId: String, questionId: String) {
        dao.deleteCollectionItem(collectionId, questionId)
    }

    // Custom categories, questions, scenarios
    suspend fun saveCustomCategory(id: String?, name: String, description: String) {
        val finalId = id ?: "cat_custom_${UUID.randomUUID().toString().take(8)}"
        dao.upsertCustomCategory(
            CustomCategoryEntity(
                id = finalId,
                name = name.trim(),
                description = description.trim()
            )
        )
    }

    suspend fun deleteCustomCategory(id: String) = dao.deleteCustomCategory(id)

    suspend fun saveCustomQuestion(
        id: String?,
        text: String,
        followUp: String,
        categoryId: String,
        topic: String,
        mood: Mood,
        type: QuestionType,
        depth: DepthLevel
    ) {
        val finalId = id ?: "q_custom_${UUID.randomUUID().toString().take(8)}"
        dao.upsertCustomQuestion(
            CustomQuestionEntity(
                id = finalId,
                text = text.trim(),
                followUp = followUp.trim(),
                categoryId = categoryId,
                topic = topic.trim().ifBlank { "My Topic" },
                moodName = mood.name,
                typeName = type.name,
                depthName = depth.name,
                updatedAt = System.currentTimeMillis()
            )
        )
        prefs.addPointsAndTrackActivity(5, getTodayKey(), getYesterdayKey(), false)
    }

    suspend fun deleteCustomQuestion(id: String) = dao.deleteCustomQuestion(id)

    suspend fun saveCustomScenario(
        id: String?,
        title: String,
        area: String,
        description: String,
        mainQuestion: String,
        followUps: List<String>,
        perspectives: List<String>,
        mood: Mood
    ) {
        val finalId = id ?: "sc_custom_${UUID.randomUUID().toString().take(8)}"
        dao.upsertCustomScenario(
            CustomScenarioEntity(
                id = finalId,
                title = title.trim(),
                area = area.trim().ifBlank { "Real Life" },
                description = description.trim(),
                mainQuestion = mainQuestion.trim(),
                followUpsText = followUps.filter { it.isNotBlank() }.joinToString("\n"),
                perspectivesText = perspectives.filter { it.isNotBlank() }.joinToString("\n"),
                moodName = mood.name
            )
        )
    }

    suspend fun deleteCustomScenario(id: String) = dao.deleteCustomScenario(id)

    // Challenges & Quizzes
    suspend fun completeChallengeStep(challengeId: String, totalDays: Int, rewardPoints: Int) {
        val existing = dao.getChallengeProgress(challengeId)
        val currentDays = existing?.completedDays ?: 0
        if (currentDays >= totalDays) return
        val nextDays = currentDays + 1
        val finished = nextDays >= totalDays
        dao.upsertChallengeProgress(
            ChallengeProgressEntity(
                challengeId = challengeId,
                completedDays = nextDays,
                lastCompletedDate = getTodayKey(),
                isFinished = finished,
                updatedAt = System.currentTimeMillis()
            )
        )
        prefs.addPointsAndTrackActivity(
            pointsToAdd = if (finished) rewardPoints else 10,
            today = getTodayKey(),
            yesterday = getYesterdayKey(),
            countAsDiscussed = true
        )
    }

    suspend fun resetChallenge(challengeId: String) {
        dao.upsertChallengeProgress(
            ChallengeProgressEntity(
                challengeId = challengeId,
                completedDays = 0,
                lastCompletedDate = "",
                isFinished = false
            )
        )
    }

    suspend fun saveQuizResult(quizId: String, traitKey: String, title: String) {
        dao.upsertQuizResult(QuizResultEntity(quizId, traitKey, title))
        prefs.addPointsAndTrackActivity(15, getTodayKey(), getYesterdayKey(), false)
    }

    // Preferences
    suspend fun setDarkMode(enabled: Boolean) = prefs.setDarkMode(enabled)
    suspend fun setTextSize(option: com.example.ui.theme.TextSizeOption) = prefs.setTextSize(option)
    suspend fun setHapticsEnabled(enabled: Boolean) = prefs.setHapticsEnabled(enabled)
    suspend fun setDailyReminder(enabled: Boolean) = prefs.setDailyReminder(enabled)
    suspend fun setTtsSpeed(speed: Float) = prefs.setTtsSpeed(speed)
    suspend fun setDefaultPartner(partner: Partner) = prefs.setDefaultPartner(partner)
    suspend fun setDisplayName(name: String) = prefs.setDisplayName(name)
    suspend fun setFocusCardMode(enabled: Boolean) = prefs.setFocusCardMode(enabled)
    suspend fun setGroupPlayers(players: List<String>) = prefs.setGroupPlayers(players)
    suspend fun setDailyGoal(goal: Int) = prefs.setDailyGoal(goal)

    // Backup Export & Import JSON
    suspend fun exportBackupJson(): String {
        val root = JSONObject()
        root.put("app", "TalkDeck")
        root.put("version", 1)
        root.put("exportedAt", System.currentTimeMillis())

        val statesArr = JSONArray()
        dao.getAllQuestionStatesNow().forEach { s ->
            statesArr.put(
                JSONObject().apply {
                    put("questionId", s.questionId)
                    put("isSaved", s.isSaved)
                    put("isDiscussed", s.isDiscussed)
                    put("note", s.note)
                }
            )
        }
        root.put("questionStates", statesArr)

        val customCatsArr = JSONArray()
        dao.getAllCustomCategoriesNow().forEach { c ->
            customCatsArr.put(
                JSONObject().apply {
                    put("id", c.id)
                    put("name", c.name)
                    put("description", c.description)
                }
            )
        }
        root.put("customCategories", customCatsArr)

        val customQsArr = JSONArray()
        dao.getAllCustomQuestionsNow().forEach { q ->
            customQsArr.put(
                JSONObject().apply {
                    put("id", q.id)
                    put("text", q.text)
                    put("followUp", q.followUp)
                    put("categoryId", q.categoryId)
                    put("topic", q.topic)
                    put("moodName", q.moodName)
                    put("typeName", q.typeName)
                    put("depthName", q.depthName)
                }
            )
        }
        root.put("customQuestions", customQsArr)

        val colsArr = JSONArray()
        dao.getAllCollectionsNow().forEach { c ->
            colsArr.put(
                JSONObject().apply {
                    put("id", c.id)
                    put("name", c.name)
                    put("description", c.description)
                    put("isBuiltIn", c.isBuiltIn)
                }
            )
        }
        root.put("collections", colsArr)

        val colItemsArr = JSONArray()
        dao.getAllCollectionItemsNow().forEach { item ->
            colItemsArr.put(
                JSONObject().apply {
                    put("collectionId", item.collectionId)
                    put("questionId", item.questionId)
                    put("note", item.note)
                }
            )
        }
        root.put("collectionItems", colItemsArr)

        val chArr = JSONArray()
        dao.getAllChallengeProgressNow().forEach { p ->
            chArr.put(
                JSONObject().apply {
                    put("challengeId", p.challengeId)
                    put("completedDays", p.completedDays)
                    put("isFinished", p.isFinished)
                }
            )
        }
        root.put("challengeProgress", chArr)

        return root.toString(2)
    }

    suspend fun importBackupJson(jsonString: String): Int {
        val root = JSONObject(jsonString)
        var imported = 0

        root.optJSONArray("customCategories")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                dao.upsertCustomCategory(
                    CustomCategoryEntity(
                        id = o.getString("id"),
                        name = o.getString("name"),
                        description = o.optString("description", "")
                    )
                )
                imported++
            }
        }
        root.optJSONArray("customQuestions")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                dao.upsertCustomQuestion(
                    CustomQuestionEntity(
                        id = o.getString("id"),
                        text = o.getString("text"),
                        followUp = o.optString("followUp", ""),
                        categoryId = o.optString("categoryId", "personal_growth"),
                        topic = o.optString("topic", "My Topic"),
                        moodName = o.optString("moodName", Mood.CASUAL.name),
                        typeName = o.optString("typeName", QuestionType.OPEN.name),
                        depthName = o.optString("depthName", DepthLevel.MEDIUM.name)
                    )
                )
                imported++
            }
        }
        root.optJSONArray("collections")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                dao.upsertCollection(
                    CollectionEntity(
                        id = o.getString("id"),
                        name = o.getString("name"),
                        description = o.optString("description", ""),
                        isBuiltIn = o.optBoolean("isBuiltIn", false)
                    )
                )
                imported++
            }
        }
        root.optJSONArray("collectionItems")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                dao.upsertCollectionItem(
                    CollectionItemEntity(
                        collectionId = o.getString("collectionId"),
                        questionId = o.getString("questionId"),
                        note = o.optString("note", "")
                    )
                )
                imported++
            }
        }
        root.optJSONArray("questionStates")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val qid = o.getString("questionId")
                val existing = dao.getQuestionState(qid)
                dao.upsertQuestionState(
                    (existing ?: QuestionStateEntity(qid)).copy(
                        isSaved = o.optBoolean("isSaved", existing?.isSaved ?: false),
                        isDiscussed = o.optBoolean("isDiscussed", existing?.isDiscussed ?: false),
                        note = o.optString("note", existing?.note ?: "")
                    )
                )
                imported++
            }
        }
        return imported
    }

    private fun CustomQuestionEntity.toDomain(): QuestionItem {
        val mood = runCatching { Mood.valueOf(moodName) }.getOrDefault(Mood.CASUAL)
        val type = runCatching { QuestionType.valueOf(typeName) }.getOrDefault(QuestionType.OPEN)
        val depth = runCatching { DepthLevel.valueOf(depthName) }.getOrDefault(DepthLevel.MEDIUM)
        return QuestionItem(
            id = id,
            text = text,
            followUp = followUp.ifBlank { "What makes you answer that way?" },
            categoryId = categoryId,
            subCategoryId = "custom",
            topic = topic,
            mood = mood,
            type = type,
            depth = depth,
            partners = listOf(Partner.ANYONE),
            tags = listOf("custom", topic.lowercase()),
            popularity = 60,
            isCustom = true
        )
    }

    private fun CustomScenarioEntity.toDomain(): ScenarioItem {
        val mood = runCatching { Mood.valueOf(moodName) }.getOrDefault(Mood.SERIOUS)
        return ScenarioItem(
            id = id,
            title = title,
            area = area,
            description = description,
            mainQuestion = mainQuestion,
            followUps = followUpsText.split("\n").map { it.trim() }.filter { it.isNotBlank() },
            perspectives = perspectivesText.split("\n").map { it.trim() }.filter { it.isNotBlank() },
            mood = mood,
            isCustom = true
        )
    }
}
