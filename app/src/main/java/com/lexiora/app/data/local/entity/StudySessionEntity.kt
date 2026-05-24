package com.lexiora.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_sessions")
data class StudySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val date: Long = System.currentTimeMillis(),
    val correctAnswers: Int = 0,
    val wrongAnswers: Int = 0,
    val duration: Long = 0,
    val type: String = "flashcard"
)
