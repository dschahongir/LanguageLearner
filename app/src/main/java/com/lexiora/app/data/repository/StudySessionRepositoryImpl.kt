package com.lexiora.app.data.repository

import com.lexiora.app.data.local.dao.StudySessionDao
import com.lexiora.app.data.local.entity.StudySessionEntity
import com.lexiora.app.domain.repository.StudySessionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StudySessionRepositoryImpl @Inject constructor(
    private val studySessionDao: StudySessionDao
) : StudySessionRepository {

    override fun getAllSessions(): Flow<List<StudySessionEntity>> =
        studySessionDao.getAllSessions()

    override fun getSessionsForDay(startOfDay: Long, endOfDay: Long): Flow<List<StudySessionEntity>> =
        studySessionDao.getSessionsForDay(startOfDay, endOfDay)

    override fun getSessionsSince(since: Long): Flow<List<StudySessionEntity>> =
        studySessionDao.getSessionsSince(since)

    override fun getTotalCorrectAnswers(): Flow<Int?> =
        studySessionDao.getTotalCorrectAnswers()

    override fun getTotalWrongAnswers(): Flow<Int?> =
        studySessionDao.getTotalWrongAnswers()

    override fun getWordsReviewedToday(startOfDay: Long, endOfDay: Long): Flow<Int?> =
        studySessionDao.getWordsReviewedToday(startOfDay, endOfDay)

    override suspend fun insertSession(session: StudySessionEntity): Long =
        studySessionDao.insertSession(session)

    override suspend fun deleteAllSessions() = studySessionDao.deleteAllSessions()
}
