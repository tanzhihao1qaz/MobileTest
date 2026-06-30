package com.example.mobiletest.model.dto

import kotlinx.serialization.Serializable

@Serializable
data class SegmentDto(
    val id: Int,
    val originAndDestinationPair: OriginDestinationPairDto

)