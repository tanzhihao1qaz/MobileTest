package com.example.mobiletest.data.datasource

import com.example.mobiletest.model.entity.BookCacheEntity

interface BookLocalDataSource {
    suspend fun getCache(): BookCacheEntity?
    suspend fun save(entity: BookCacheEntity)
    suspend fun clear()
    fun isExpired(entity: BookCacheEntity): Boolean
}