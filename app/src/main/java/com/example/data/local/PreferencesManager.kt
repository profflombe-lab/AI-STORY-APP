package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.Partner
import com.example.ui.theme.TextSizeOption
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.talkDeckPrefs by preferencesDataStore(name = "talkdeck_prefs")

data class UserPreferences(
    val darkMode: Boolean = true,
    val textSize: TextSizeOption = TextSizeOption.NORMAL,
    val hapticsEnabled: Boolean = true,
    val dailyReminderEnabled: Boolean = false,
    val ttsSpeed: Float = 0.95f,
    val defaultPartner: Partner = Partner.ANYONE,
    val displayName: String = "",
    val points: Int = 0,
    val dailyGoalCount: Int = 3,
    val discussedTodayCount: Int = 0,
    val lastActiveDate: String = "",
    val streakDays: Int = 1,
    val focusCardMode: Boolean = false,
    val groupPlayersCsv: String = "Alex,Sam,Jordan,Maya"
)

class PreferencesManager(private val context: Context) {

    private object Keys {
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val TEXT_SIZE = stringPreferencesKey("text_size")
        val HAPTICS = booleanPreferencesKey("haptics_enabled")
        val DAILY_REMINDER = booleanPreferencesKey("daily_reminder")
        val TTS_SPEED = floatPreferencesKey("tts_speed")
        val DEFAULT_PARTNER = stringPreferencesKey("default_partner")
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val POINTS = intPreferencesKey("points")
        val DAILY_GOAL = intPreferencesKey("daily_goal")
        val DISCUSSED_TODAY = intPreferencesKey("discussed_today")
        val LAST_ACTIVE_DATE = stringPreferencesKey("last_active_date")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val FOCUS_CARD_MODE = booleanPreferencesKey("focus_card_mode")
        val GROUP_PLAYERS = stringPreferencesKey("group_players")
    }

    val preferencesFlow: Flow<UserPreferences> = context.talkDeckPrefs.data.map { p ->
        UserPreferences(
            darkMode = p[Keys.DARK_MODE] ?: true,
            textSize = runCatching { TextSizeOption.valueOf(p[Keys.TEXT_SIZE] ?: "NORMAL") }
                .getOrDefault(TextSizeOption.NORMAL),
            hapticsEnabled = p[Keys.HAPTICS] ?: true,
            dailyReminderEnabled = p[Keys.DAILY_REMINDER] ?: false,
            ttsSpeed = p[Keys.TTS_SPEED] ?: 0.95f,
            defaultPartner = runCatching { Partner.valueOf(p[Keys.DEFAULT_PARTNER] ?: "ANYONE") }
                .getOrDefault(Partner.ANYONE),
            displayName = p[Keys.DISPLAY_NAME] ?: "",
            points = p[Keys.POINTS] ?: 0,
            dailyGoalCount = p[Keys.DAILY_GOAL] ?: 3,
            discussedTodayCount = p[Keys.DISCUSSED_TODAY] ?: 0,
            lastActiveDate = p[Keys.LAST_ACTIVE_DATE] ?: "",
            streakDays = p[Keys.STREAK_DAYS] ?: 1,
            focusCardMode = p[Keys.FOCUS_CARD_MODE] ?: false,
            groupPlayersCsv = p[Keys.GROUP_PLAYERS] ?: "Alex,Sam,Jordan,Maya"
        )
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.talkDeckPrefs.edit { it[Keys.DARK_MODE] = enabled }
    }

    suspend fun setTextSize(option: TextSizeOption) {
        context.talkDeckPrefs.edit { it[Keys.TEXT_SIZE] = option.name }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.talkDeckPrefs.edit { it[Keys.HAPTICS] = enabled }
    }

    suspend fun setDailyReminder(enabled: Boolean) {
        context.talkDeckPrefs.edit { it[Keys.DAILY_REMINDER] = enabled }
    }

    suspend fun setTtsSpeed(speed: Float) {
        context.talkDeckPrefs.edit { it[Keys.TTS_SPEED] = speed.coerceIn(0.65f, 1.4f) }
    }

    suspend fun setDefaultPartner(partner: Partner) {
        context.talkDeckPrefs.edit { it[Keys.DEFAULT_PARTNER] = partner.name }
    }

    suspend fun setDisplayName(name: String) {
        context.talkDeckPrefs.edit { it[Keys.DISPLAY_NAME] = name.trim().take(24) }
    }

    suspend fun setFocusCardMode(enabled: Boolean) {
        context.talkDeckPrefs.edit { it[Keys.FOCUS_CARD_MODE] = enabled }
    }

    suspend fun setGroupPlayers(players: List<String>) {
        context.talkDeckPrefs.edit {
            it[Keys.GROUP_PLAYERS] = players.map { n -> n.trim() }.filter { n -> n.isNotBlank() }.joinToString(",")
        }
    }

    suspend fun setDailyGoal(goal: Int) {
        context.talkDeckPrefs.edit { it[Keys.DAILY_GOAL] = goal.coerceIn(1, 20) }
    }

    suspend fun addPointsAndTrackActivity(pointsToAdd: Int, today: String, yesterday: String, countAsDiscussed: Boolean = false) {
        context.talkDeckPrefs.edit { prefs ->
            prefs[Keys.POINTS] = (prefs[Keys.POINTS] ?: 0) + pointsToAdd
            val lastDate = prefs[Keys.LAST_ACTIVE_DATE] ?: ""
            if (lastDate != today) {
                val currentStreak = prefs[Keys.STREAK_DAYS] ?: 1
                prefs[Keys.STREAK_DAYS] = if (lastDate == yesterday) currentStreak + 1 else 1
                prefs[Keys.LAST_ACTIVE_DATE] = today
                prefs[Keys.DISCUSSED_TODAY] = if (countAsDiscussed) 1 else 0
            } else if (countAsDiscussed) {
                prefs[Keys.DISCUSSED_TODAY] = (prefs[Keys.DISCUSSED_TODAY] ?: 0) + 1
            }
        }
    }
}
