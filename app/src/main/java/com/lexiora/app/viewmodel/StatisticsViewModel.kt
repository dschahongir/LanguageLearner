package com.lexiora.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lexiora.app.data.datastore.PreferencesManager
import com.lexiora.app.data.local.entity.StudySessionEntity
import com.lexiora.app.domain.repository.StudySessionRepository
import com.lexiora.app.domain.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

data class DayActivity(
    val dayOfWeek: String,
    val count: Int
)

data class StatisticsUiState(
    val totalWords: Int = 0,
    val learnedWords: Int = 0,
    val masteredWords: Int = 0,
    val streakCount: Int = 0,
    val totalCorrect: Int = 0,
    val totalWrong: Int = 0,
    val weeklyActivity: List<DayActivity> = emptyList(),
    val recentSessions: List<StudySessionEntity> = emptyList(),
    val studyDaysThisMonth: Set<Int> = emptySet()
) {
    val accuracy: Float
        get() = if (totalCorrect + totalWrong > 0) totalCorrect.toFloat() / (totalCorrect + totalWrong) else 0f
    val masteryPercentage: Float
        get() = if (totalWords > 0) masteredWords.toFloat() / totalWords else 0f
}

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val wordRepository: WordRepository,
    private val sessionRepository: StudySessionRepository,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()

    init {
        loadStatistics()
    }

    private fun loadStatistics() {
        val sevenDaysAgo = System.currentTimeMillis() - 7 * 86_400_000L
        val startOfMonth = Calendar.getInstance().apply {
            set(Calendar.DAY_OF_MONTH, 1)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis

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
            wordRepository.getMasteredWordCount().collect { mastered ->
                _uiState.update { it.copy(masteredWords = mastered) }
            }
        }
        viewModelScope.launch {
            preferencesManager.streakCount.collect { streak ->
                _uiState.update { it.copy(streakCount = streak) }
            }
        }
        viewModelScope.launch {
            combine(
                sessionRepository.getTotalCorrectAnswers(),
                sessionRepository.getTotalWrongAnswers()
            ) { correct, wrong ->
                Pair(correct ?: 0, wrong ?: 0)
            }.collect { (correct, wrong) ->
                _uiState.update { it.copy(totalCorrect = correct, totalWrong = wrong) }
            }
        }
        viewModelScope.launch {
            sessionRepository.getSessionsSince(sevenDaysAgo).collect { sessions ->
                val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                val weeklyMap = mutableMapOf<Int, Int>()
                sessions.forEach { session ->
                    val cal = Calendar.getInstance().apply { timeInMillis = session.date }
                    val dow = (cal.get(Calendar.DAY_OF_WEEK) + 5) % 7
                    weeklyMap[dow] = (weeklyMap[dow] ?: 0) + session.correctAnswers + session.wrongAnswers
                }
                val weekly = dayNames.mapIndexed { i, name ->
                    DayActivity(name, weeklyMap[i] ?: 0)
                }
                _uiState.update { it.copy(weeklyActivity = weekly, recentSessions = sessions.take(10)) }
            }
        }
        viewModelScope.launch {
            sessionRepository.getSessionsSince(startOfMonth).collect { sessions ->
                val studyDays = sessions.map { session ->
                    Calendar.getInstance().apply { timeInMillis = session.date }.get(Calendar.DAY_OF_MONTH)
                }.toSet()
                _uiState.update { it.copy(studyDaysThisMonth = studyDays) }
            }
        }
    }
}
