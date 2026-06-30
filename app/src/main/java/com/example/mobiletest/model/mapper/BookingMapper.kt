package com.example.mobiletest.model.mapper

import com.example.mobiletest.model.entity.Book
import com.example.mobiletest.model.entity.Destination
import com.example.mobiletest.model.entity.Origin
import com.example.mobiletest.model.entity.OriginAndDestinationPair
import com.example.mobiletest.model.entity.Segment
import com.example.mobiletest.model.dto.BookResponse
import com.example.mobiletest.model.ui.BookItemUiModel


object BookingMapper {

    fun toDomain(dto: BookResponse): Book {

        return Book(
            shipReference = dto.shipReference,
            shipToken = dto.shipToken,
            canIssueTicketChecking = dto.canIssueTicketChecking,
            expiryTime = dto.expiryTime,
            duration = dto.duration,
            segments = dto.segments.map { segment ->
                Segment(
                    id = segment.id,
                    originAndDestinationPair = OriginAndDestinationPair(
                        origin = Origin(
                            code = segment.originAndDestinationPair.origin.code,
                            displayName = segment.originAndDestinationPair.origin.displayName,
                            url = segment.originAndDestinationPair.origin.url
                        ),
                        destination = Destination(
                            code = segment.originAndDestinationPair.destination.code,
                            displayName = segment.originAndDestinationPair.destination.displayName,
                            url = segment.originAndDestinationPair.destination.url
                        )
                    )
                )
            }

        )
    }

    fun toUiModel(booking: Book): List<BookItemUiModel> {
        return booking.segments.map {
            BookItemUiModel(
                id = it.id,
                route = "${it.originAndDestinationPair.origin.displayName} → ${it.originAndDestinationPair.destination.displayName}",
                originCity = it.originAndDestinationPair.originCity,
                destinationCity = it.originAndDestinationPair.destinationCity
            )
        }
    }
}