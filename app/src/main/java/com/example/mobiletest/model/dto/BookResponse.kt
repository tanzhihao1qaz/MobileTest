package com.example.mobiletest.model.dto
import kotlinx.serialization.Serializable

@Serializable
data class BookResponse(

    val shipReference: String,

    val shipToken: String,

    val canIssueTicketChecking: Boolean,

    val expiryTime: String,

    val duration: Int,

    val segments: List<SegmentDto>

)