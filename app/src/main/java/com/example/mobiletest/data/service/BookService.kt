package com.example.mobiletest.data.service

import com.example.mobiletest.model.dto.BookResponse
import com.example.mobiletest.model.entity.Book

// 只负责网络请求
interface BookService {
    suspend fun getBook(): BookResponse
}