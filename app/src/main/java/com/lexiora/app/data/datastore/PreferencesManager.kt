package com.lexiora.app.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "lexiora_preferences")

@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        private val THEME_MODE = stringPreferencesKey("theme_mode")
        private val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        private val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        private val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        private val DAILY_GOAL = intPreferencesKey("daily_goal")
        private val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        private val STREAK_COUNT = intPreferencesKey("streak_count")
        private val LAST_STUDY_DATE = longPreferencesKey("last_study_date")
    }

    val themeMode: Flow<String> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[THEME_MODE] ?: "system" }

    val notificationsEnabled: Flow<Boolean> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[NOTIFICATIONS_ENABLED] ?: true }

    val reminderHour: Flow<Int> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[REMINDER_HOUR] ?: 9 }

    val reminderMinute: Flow<Int> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[REMINDER_MINUTE] ?: 0 }

    val dailyGoal: Flow<Int> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[DAILY_GOAL] ?: 10 }

    val onboardingCompleted: Flow<Boolean> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[ONBOARDING_COMPLETED] ?: false }

    val streakCount: Flow<Int> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[STREAK_COUNT] ?: 0 }

    val lastStudyDate: Flow<Long> = context.dataStore.data
        .catch { emit(emptyPreferences()) }
        .map { it[LAST_STUDY_DATE] ?: 0L }

    suspend fun setThemeMode(mode: String) {
        context.dataStore.edit { it[THEME_MODE] = mode }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[NOTIFICATIONS_ENABLED] = enabled }
    }

    suspend fun setReminderTime(hour: Int, minute: Int) {
        context.dataStore.edit {
            it[REMINDER_HOUR] = hour
            it[REMINDER_MINUTE] = minute
        }
    }

    suspend fun setDailyGoal(goal: Int) {
        context.dataStore.edit { it[DAILY_GOAL] = goal }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.dataStore.edit { it[ONBOARDING_COMPLETED] = completed }
    }

    suspend fun updateStreak(streak: Int, date: Long) {
        context.dataStore.edit {
            it[STREAK_COUNT] = streak
            it[LAST_STUDY_DATE] = date
        }
    }

    suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}
