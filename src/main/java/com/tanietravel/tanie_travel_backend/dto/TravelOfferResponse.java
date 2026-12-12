package com.tanietravel.tanie_travel_backend.dto;

import com.tanietravel.tanie_travel_backend.enums.CurrencyCode;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record TravelOfferResponse(
        Long id,
        String externalId,
        Long hotelId,
        String hotelName,
        Integer hotelStars,
        BigDecimal hotelRating,
        Long destinationId,
        String destinationName,
        String countryName,
        Long departureCityId,
        String departureCityName,
        Long tourOperatorId,
        String tourOperatorName,
        Long mealTypeId,
        String mealTypeName,
        LocalDate departureDate,
        LocalDate returnDate,
        Integer nights,
        Integer adults,
        Integer children,
        BigDecimal price,
        CurrencyCode currency,
        Integer availablePlaces,
        LocalDateTime createdAt,
        String roomType,
        String hotelThumbnailUrl,
        boolean active

) {
}