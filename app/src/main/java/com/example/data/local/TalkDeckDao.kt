package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TalkDeckDao {

    // Question states
    @Query("SELECT * FROM question_states")
    fun observeAllQuestionStates(): Flow<List<QuestionStateEntity>>

    @Query("SELECT * FROM question_states WHERE questionId = :id LIMIT 1")
    suspend fun getQuestionState(id: String): QuestionStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuestionState(state: QuestionStateEntity)

    @Query("SELECT * FROM question_states WHERE isSaved = 1 ORDER BY updatedAt DESC")
    fun observeSavedStates(): Flow<List<QuestionStateEntity>>

    @Query("SELECT * FROM question_states WHERE isDiscussed = 1 ORDER BY updatedAt DESC")
    fun observeDiscussedStates(): Flow<List<QuestionStateEntity>>

    // Custom categories
    @Query("SELECT * FROM custom_categories ORDER BY createdAt DESC")
    fun observeCustomCategories(): Flow<List<CustomCategoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomCategory(category: CustomCategoryEntity)

    @Query("DELETE FROM custom_categories WHERE id = :id")
    suspend fun deleteCustomCategory(id: String)

    // Custom questions
    @Query("SELECT * FROM custom_questions ORDER BY updatedAt DESC")
    fun observeCustomQuestions(): Flow<List<CustomQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomQuestion(question: CustomQuestionEntity)

    @Query("DELETE FROM custom_questions WHERE id = :id")
    suspend fun deleteCustomQuestion(id: String)

    // Custom scenarios
    @Query("SELECT * FROM custom_scenarios ORDER BY createdAt DESC")
    fun observeCustomScenarios(): Flow<List<CustomScenarioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomScenario(scenario: CustomScenarioEntity)

    @Query("DELETE FROM custom_scenarios WHERE id = :id")
    suspend fun deleteCustomScenario(id: String)

    // Collections
    @Query("SELECT * FROM collections ORDER BY isBuiltIn DESC, createdAt ASC")
    fun observeCollections(): Flow<List<CollectionEntity>>

    @Query("SELECT COUNT(*) FROM collections")
    suspend fun countCollections(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCollection(collection: CollectionEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCollectionsIgnore(collections: List<CollectionEntity>)

    @Update
    suspend fun updateCollection(collection: CollectionEntity)

    @Query("DELETE FROM collections WHERE id = :id")
    suspend fun deleteCollection(id: String)

    // Collection items
    @Query("SELECT * FROM collection_items ORDER BY addedAt DESC")
    fun observeAllCollectionItems(): Flow<List<CollectionItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCollectionItem(item: CollectionItemEntity)

    @Query("DELETE FROM collection_items WHERE collectionId = :collectionId AND questionId = :questionId")
    suspend fun deleteCollectionItem(collectionId: String, questionId: String)

    @Query("DELETE FROM collection_items WHERE collectionId = :collectionId")
    suspend fun deleteItemsInCollection(collectionId: String)

    // History
    @Query("SELECT * FROM history_entries ORDER BY timestamp DESC LIMIT 100")
    fun observeHistory(): Flow<List<HistoryEntryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(entry: HistoryEntryEntity)

    @Query("DELETE FROM history_entries")
    suspend fun clearHistory()

    // Challenges
    @Query("SELECT * FROM challenge_progress")
    fun observeChallengeProgress(): Flow<List<ChallengeProgressEntity>>

    @Query("SELECT * FROM challenge_progress WHERE challengeId = :id LIMIT 1")
    suspend fun getChallengeProgress(id: String): ChallengeProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChallengeProgress(progress: ChallengeProgressEntity)

    // Quiz results
    @Query("SELECT * FROM quiz_results ORDER BY completedAt DESC")
    fun observeQuizResults(): Flow<List<QuizResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuizResult(result: QuizResultEntity)

    // Full snapshot helpers for backup/restore
    @Query("SELECT * FROM question_states")
    suspend fun getAllQuestionStatesNow(): List<QuestionStateEntity>

    @Query("SELECT * FROM custom_categories")
    suspend fun getAllCustomCategoriesNow(): List<CustomCategoryEntity>

    @Query("SELECT * FROM custom_questions")
    suspend fun getAllCustomQuestionsNow(): List<CustomQuestionEntity>

    @Query("SELECT * FROM custom_scenarios")
    suspend fun getAllCustomScenariosNow(): List<CustomScenarioEntity>

    @Query("SELECT * FROM collections")
    suspend fun getAllCollectionsNow(): List<CollectionEntity>

    @Query("SELECT * FROM collection_items")
    suspend fun getAllCollectionItemsNow(): List<CollectionItemEntity>

    @Query("SELECT * FROM challenge_progress")
    suspend fun getAllChallengeProgressNow(): List<ChallengeProgressEntity>
}
