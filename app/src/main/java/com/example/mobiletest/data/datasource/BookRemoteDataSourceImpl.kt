package com.example.mobiletest.data.datasource

import com.example.mobiletest.model.dto.BookResponse
import com.example.mobiletest.common.Result
import com.example.mobiletest.data.service.BookService

class BookRemoteDataSourceImpl(private val service: BookService) : BookRemoteDataSource {
    override suspend fun getBooking(): Result<BookResponse> {
        return try {
            Result.Success(service.getBook())
        } catch (e: Exception) {
            Result.Error(e)
        }
    }
}