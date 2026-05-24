package com.lexiora.app.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.*
import com.lexiora.app.data.datastore.PreferencesManager
import com.lexiora.app.domain.repository.CollectionRepository
import com.lexiora.app.domain.repository.StudySessionRepository
import com.lexiora.app.domain.repository.WordRepository
import com.lexiora.app.worker.ReminderWorker
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.concurrent.TimeUnit
import javax.inject.Inject

data class SettingsUiState(
    val themeMode: String = "system",
    val notificationsEnabled: Boolean = true,
    val reminderHour: Int = 9,
    val reminderMinute: Int = 0,
    val dailyGoal: Int = 10
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager,
    private val wordRepository: WordRepository,
    private val collectionRepository: CollectionRepository,
    private val sessionRepository: StudySessionRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        viewModelScope.launch {
            combine(
                preferencesManager.themeMode,
                preferencesManager.notificationsEnabled,
                preferencesManager.reminderHour,
                preferencesManager.reminderMinute,
                preferencesManager.dailyGoal
            ) { theme, notif, hour, minute, goal ->
                SettingsUiState(
                    themeMode = theme,
                    notificationsEnabled = notif,
                    reminderHour = hour,
                    reminderMinute = minute,
                    dailyGoal = goal
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch { preferencesManager.setThemeMode(mode) }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesManager.setNotificationsEnabled(enabled)
            if (enabled) scheduleReminder() else cancelReminder()
        }
    }

    fun setReminderTime(hour: Int, minute: Int) {
        viewModelScope.launch {
            preferencesManager.setReminderTime(hour, minute)
            scheduleReminder()
        }
    }

    fun setDailyGoal(goal: Int) {
        viewModelScope.launch { preferencesManager.setDailyGoal(goal) }
    }

    fun resetProgress() {
        viewModelScope.launch {
            sessionRepository.deleteAllSessions()
            wordRepository.deleteAllWords()
            collectionRepository.deleteAllCollections()
            preferencesManager.clearAll()
        }
    }

    private fun scheduleReminder() {
        val state = _uiState.value
        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, state.reminderHour)
            set(Calendar.MINUTE, state.reminderMinute)
            set(Calendar.SECOND, 0)
        }
        if (target.before(now)) target.add(Calendar.DAY_OF_YEAR, 1)
        val delay = target.timeInMillis - now.timeInMillis

        val request = PeriodicWorkRequestBuilder<ReminderWorker>(1, TimeUnit.DAYS)
            .setInitialDelay(delay, TimeUnit.MILLISECONDS)
            .addTag("lexiora_reminder")
            .build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "lexiora_reminder",
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }

    private fun cancelReminder() {
        WorkManager.getInstance(context).cancelUniqueWork("lexiora_reminder")
    }
}
