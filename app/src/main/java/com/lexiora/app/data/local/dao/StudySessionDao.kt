package com.lexiora.app.data.local.dao

import androidx.room.*
import com.lexiora.app.data.local.entity.StudySessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudySessionDao {

    @Query("SELECT * FROM study_sessions ORDER BY date DESC")
    fun getAllSessions(): Flow<List<StudySessionEntity>>

    @Query("SELECT * FROM study_sessions WHERE date >= :startOfDay AND date <= :endOfDay")
    fun getSessionsForDay(startOfDay: Long, endOfDay: Long): Flow<List<StudySessionEntity>>

    @Query("SELECT * FROM study_sessions WHERE date >= :since ORDER BY date DESC")
    fun getSessionsSince(since: Long): Flow<List<StudySessionEntity>>

    @Query("SELECT SUM(correctAnswers) FROM study_sessions")
    fun getTotalCorrectAnswers(): Flow<Int?>

    @Query("SELECT SUM(wrongAnswers) FROM study_sessions")
    fun getTotalWrongAnswers(): Flow<Int?>

    @Query("SELECT SUM(correctAnswers + wrongAnswers) FROM study_sessions WHERE date >= :startOfDay AND date <= :endOfDay")
    fun getWordsReviewedToday(startOfDay: Long, endOfDay: Long): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSession(session: StudySessionEntity): Long

    @Query("DELETE FROM study_sessions")
    suspend fun deleteAllSessions()
}
