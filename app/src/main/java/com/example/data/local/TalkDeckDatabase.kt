package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        QuestionStateEntity::class,
        CustomCategoryEntity::class,
        CustomQuestionEntity::class,
        CustomScenarioEntity::class,
        CollectionEntity::class,
        CollectionItemEntity::class,
        HistoryEntryEntity::class,
        ChallengeProgressEntity::class,
        QuizResultEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class TalkDeckDatabase : RoomDatabase() {
    abstract fun talkDeckDao(): TalkDeckDao

    companion object {
        @Volatile
        private var INSTANCE: TalkDeckDatabase? = null

        fun getInstance(context: Context): TalkDeckDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    TalkDeckDatabase::class.java,
                    "talkdeck.db"
                ).fallbackToDestructiveMigration(dropAllTables = false)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
