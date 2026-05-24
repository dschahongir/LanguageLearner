package com.lexiora.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "collections")
data class CollectionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String = "",
    val language: String = "English",
    val emoji: String = "📚",
    val createdAt: Long = System.currentTimeMillis()
)
