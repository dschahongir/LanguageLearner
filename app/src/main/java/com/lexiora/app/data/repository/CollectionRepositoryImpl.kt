package com.lexiora.app.data.repository

import com.lexiora.app.data.local.dao.CollectionDao
import com.lexiora.app.data.local.entity.CollectionEntity
import com.lexiora.app.domain.repository.CollectionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CollectionRepositoryImpl @Inject constructor(
    private val collectionDao: CollectionDao
) : CollectionRepository {

    override fun getAllCollections(): Flow<List<CollectionEntity>> =
        collectionDao.getAllCollections()

    override suspend fun getCollectionById(id: Long): CollectionEntity? =
        collectionDao.getCollectionById(id)

    override fun getCollectionCount(): Flow<Int> = collectionDao.getCollectionCount()

    override suspend fun insertCollection(collection: CollectionEntity): Long =
        collectionDao.insertCollection(collection)

    override suspend fun insertCollections(collections: List<CollectionEntity>) =
        collectionDao.insertCollections(collections)

    override suspend fun updateCollection(collection: CollectionEntity) =
        collectionDao.updateCollection(collection)

    override suspend fun deleteCollection(collection: CollectionEntity) =
        collectionDao.deleteCollection(collection)

    override suspend fun deleteAllCollections() = collectionDao.deleteAllCollections()
}
