package com.example.mobiletest.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class OriginDto(
    val code: String,
    val displayName: String,
    val url: String
)