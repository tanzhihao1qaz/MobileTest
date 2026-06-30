package com.example.mobiletest.model.dto
import kotlinx.serialization.Serializable

@Serializable
data class OriginDestinationPairDto(
    val origin: OriginDto,
    val destination: DestinationDto,
    val originCity: String,
    val destinationCity: String

)