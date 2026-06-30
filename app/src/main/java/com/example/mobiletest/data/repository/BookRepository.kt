package com.example.mobiletest.data.repository

import com.example.mobiletest.common.UiState
import com.example.mobiletest.model.ui.BookItemUiModel
import kotlinx.coroutines.flow.StateFlow

interface BookRepository {
    val bookState: StateFlow<UiState<List<BookItemUiModel>>>
    suspend fun load()
    suspend fun refresh()
}