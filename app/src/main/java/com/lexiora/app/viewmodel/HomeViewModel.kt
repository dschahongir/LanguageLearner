package com.lexiora.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lexiora.app.data.datastore.PreferencesManager
import com.lexiora.app.data.local.entity.WordEntity
import com.lexiora.app.domain.repository.StudySessionRepository
import com.lexiora.app.domain.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

data class HomeUiState(
    val greeting: String = "",
    val streakCount: Int = 0,
    val dailyGoal: Int = 10,
    val wordsReviewedToday: Int = 0,
    val totalWords: Int = 0,
    val learnedWords: Int = 0,
    val wordsForReview: List<WordEntity> = emptyList(),
    val recentWords: List<WordEntity> = emptyList(),
    val accuracy: Float = 0f
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val wordRepository: WordRepository,
    private val sessionRepository: StudySessionRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val startOfDay = cal.timeInMillis
        val endOfDay = startOfDay + 86_400_000L

        _uiState.update { it.copy(greeting = getGreeting()) }

        viewModelScope.launch {
            preferencesManager.streakCount.collect { streak ->
                _uiState.update { it.copy(streakCount = streak) }
            }
        }
        viewModelScope.launch {
            preferencesManager.dailyGoal.collect { goal ->
                _uiState.update { it.copy(dailyGoal = goal) }
            }
        }
        viewModelScope.launch {
            wordRepository.getTotalWordCount().collect { total ->
                _uiState.update { it.copy(totalWords = total) }
            }
        }
        viewModelScope.launch {
            wordRepository.getLearnedWordCount().collect { learned ->
                _uiState.update { it.copy(learnedWords = learned) }
            }
        }
        viewModelScope.launch {
            wordRepository.getWordsForReview().collect { words ->
                _uiState.update { it.copy(
                    wordsForReview = words.take(20),
                    recentWords = words.take(5)
                ) }
            }
        }
        viewModelScope.launch {
            sessionRepository.getWordsReviewedToday(startOfDay, endOfDay).collect { count ->
                _uiState.update { it.copy(wordsReviewedToday = count ?: 0) }
            }
        }
        viewModelScope.launch {
            combine(
                sessionRepository.getTotalCorrectAnswers(),
                sessionRepository.getTotalWrongAnswers()
            ) { correct, wrong ->
                val c = correct ?: 0
                val w = wrong ?: 0
                if (c + w > 0) c.toFloat() / (c + w) else 0f
            }.collect { accuracy ->
                _uiState.update { it.copy(accuracy = accuracy) }
            }
        }
    }

    fun updateStreak() {
        viewModelScope.launch {
            val today = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val lastDate = preferencesManager.lastStudyDate.first()
            val currentStreak = preferencesManager.streakCount.first()

            val yesterday = today - 86_400_000L
            val newStreak = when {
                lastDate == today -> currentStreak
                lastDate == yesterday -> currentStreak + 1
                lastDate == 0L -> 1
                else -> 1
            }
            preferencesManager.updateStreak(newStreak, today)
        }
    }

    private fun getGreeting(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when {
            hour < 6 -> "Good night"
            hour < 12 -> "Good morning"
            hour < 18 -> "Good afternoon"
            else -> "Good evening"
        }
    }
}
