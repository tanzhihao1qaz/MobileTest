package com.example.mobiletest.model.entity

import com.example.mobiletest.data.objectbox.converter.SegmentsConverter
import io.objectbox.annotation.Convert
import io.objectbox.annotation.Entity
import io.objectbox.annotation.Id
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Entity
@Serializable
data class Book(
    @Id(assignable = true)
    var id: Long = 0L,
    @SerialName("canIssueTicketChecking")
    val canIssueTicketChecking: Boolean = false,
    @SerialName("duration")
    val duration: Int = 0,
    @SerialName("expiryTime")
    val expiryTime: String = "",
    @SerialName("segments")
    @Convert(converter = SegmentsConverter::class, dbType = String::class)
    val segments: List<Segment> = listOf(),
    @SerialName("shipReference")
    val shipReference: String = "",
    @SerialName("shipToken")
    val shipToken: String = ""
)

@Serializable
data class Segment(
    @SerialName("id")
    val id: Int = 0,
    @SerialName("originAndDestinationPair")
    val originAndDestinationPair: OriginAndDestinationPair = OriginAndDestinationPair()
)

@Serializable
data class OriginAndDestinationPair(
    @SerialName("destination")
    val destination: Destination = Destination(),
    @SerialName("destinationCity")
    val destinationCity: String = "",
    @SerialName("origin")
    val origin: Origin = Origin(),
    @SerialName("originCity")
    val originCity: String = ""
)

@Serializable
data class Destination(
    @SerialName("code")
    val code: String = "",
    @SerialName("displayName")
    val displayName: String = "",
    @SerialName("url")
    val url: String = ""
)

@Serializable
data class Origin(
    @SerialName("code")
    val code: String = "",
    @SerialName("displayName")
    val displayName: String = "",
    @SerialName("url")
    val url: String = ""
)