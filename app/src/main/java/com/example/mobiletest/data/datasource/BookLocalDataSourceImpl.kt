package com.example.mobiletest.data.datasource

import com.example.mobiletest.common.CachePolicy
import com.example.mobiletest.data.objectbox.ObjectBoxManager
import com.example.mobiletest.model.entity.BookCacheEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class BookLocalDataSourceImpl : BookLocalDataSource {
    override suspend fun getCache(): BookCacheEntity? {
        return withContext(Dispatchers.IO) {
            ObjectBoxManager.bookCacheBox.get(1)
        }
    }

    override suspend fun save(entity: BookCacheEntity) {
        withContext(Dispatchers.IO) {
            ObjectBoxManager.bookCacheBox.put(entity)
        }

    }

    override suspend fun clear() {
        withContext(Dispatchers.IO) {
            ObjectBoxManager.bookCacheBox.removeAll()
        }
    }

    override fun isExpired(entity: BookCacheEntity): Boolean {
        return System.currentTimeMillis() - entity.updateTime > CachePolicy.BOOKING_CACHE_EXPIRE
    }
}