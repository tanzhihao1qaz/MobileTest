package com.example.mobiletest.data.datasource

import com.example.mobiletest.model.dto.BookResponse
import com.example.mobiletest.common.Result


interface BookRemoteDataSource {
    suspend fun getBooking(): Result<BookResponse>
}