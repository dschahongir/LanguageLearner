package com.lexiora.app.domain.repository

import com.lexiora.app.data.local.entity.CollectionEntity
import kotlinx.coroutines.flow.Flow

interface CollectionRepository {
    fun getAllCollections(): Flow<List<CollectionEntity>>
    suspend fun getCollectionById(id: Long): CollectionEntity?
    fun getCollectionCount(): Flow<Int>
    suspend fun insertCollection(collection: CollectionEntity): Long
    suspend fun insertCollections(collections: List<CollectionEntity>)
    suspend fun updateCollection(collection: CollectionEntity)
    suspend fun deleteCollection(collection: CollectionEntity)
    suspend fun deleteAllCollections()
}
