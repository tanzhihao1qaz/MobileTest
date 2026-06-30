package com.example.mobiletest.data.repository

import com.example.mobiletest.common.UiState
import com.example.mobiletest.data.datasource.BookRemoteDataSource
import com.example.mobiletest.data.datasource.BookLocalDataSource
import com.example.mobiletest.model.ui.BookItemUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class BookRepositoryImpl(
    private val localDataSource: BookLocalDataSource,
    private val remoteDataSource: BookRemoteDataSource
) : BookRepository {

    private val _bookingState = MutableStateFlow<UiState<List<BookItemUiModel>>>(UiState.Loading)

    override val bookState: StateFlow<UiState<List<BookItemUiModel>>>
        get() = _bookingState.asStateFlow()

    override suspend fun load() {
        val cache = localDataSource.getCache()
        // 有缓存，立即展示
        if (cache != null) {
            emitCache(cache)
            // 缓存没有过期
            if (localDataSource.getCache() != null && !localDataSource.isExpired(localDataSource.getCache()!!)) {
                return
            }
        }
        // 没缓存或缓存过期
        refresh()
    }

    override suspend fun refresh() {
        TODO("Not yet implemented")
    }

}