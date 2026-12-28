package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "question_states")
data class QuestionStateEntity(
    @PrimaryKey val questionId: String,
    val isSaved: Boolean = false,
    val isDiscussed: Boolean = false,
    val isSkipped: Boolean = false,
    val note: String = "",
    val viewCount: Int = 0,
    val lastViewedAt: Long = 0L,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_categories")
data class CustomCategoryEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_questions")
data class CustomQuestionEntity(
    @PrimaryKey val id: String,
    val text: String,
    val followUp: String,
    val categoryId: String,
    val topic: String,
    val moodName: String,
    val typeName: String,
    val depthName: String,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "custom_scenarios")
data class CustomScenarioEntity(
    @PrimaryKey val id: String,
    val title: String,
    val area: String,
    val description: String,
    val mainQuestion: String,
    val followUpsText: String,
    val perspectivesText: String,
    val moodName: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "collections")
data class CollectionEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val isBuiltIn: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "collection_items",
    primaryKeys = ["collectionId", "questionId"]
)
data class CollectionItemEntity(
    val collectionId: String,
    val questionId: String,
    val note: String = "",
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "history_entries")
data class HistoryEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: String,
    val categoryId: String,
    val topic: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "challenge_progress")
data class ChallengeProgressEntity(
    @PrimaryKey val challengeId: String,
    val completedDays: Int = 0,
    val lastCompletedDate: String = "",
    val isFinished: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey val quizId: String,
    val traitKey: String,
    val title: String,
    val completedAt: Long = System.currentTimeMillis()
)
