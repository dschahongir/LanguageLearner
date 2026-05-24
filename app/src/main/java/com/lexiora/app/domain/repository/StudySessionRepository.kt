package com.lexiora.app.domain.repository

import com.lexiora.app.data.local.entity.StudySessionEntity
import kotlinx.coroutines.flow.Flow

interface StudySessionRepository {
    fun getAllSessions(): Flow<List<StudySessionEntity>>
    fun getSessionsForDay(startOfDay: Long, endOfDay: Long): Flow<List<StudySessionEntity>>
    fun getSessionsSince(since: Long): Flow<List<StudySessionEntity>>
    fun getTotalCorrectAnswers(): Flow<Int?>
    fun getTotalWrongAnswers(): Flow<Int?>
    fun getWordsReviewedToday(startOfDay: Long, endOfDay: Long): Flow<Int?>
    suspend fun insertSession(session: StudySessionEntity): Long
    suspend fun deleteAllSessions()
}
