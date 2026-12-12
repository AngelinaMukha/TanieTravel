package com.tanietravel.tanie_travel_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OfferSearchCriteria(
        Long departureCityId,
        Long destinationId,
        LocalDate departureFrom,
        LocalDate departureTo,
        Integer nights,
        Integer adults,
        Integer children,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        Integer minHotelStars,
        BigDecimal minHotelRating,
        Long tourOperatorId,
        Long mealTypeId
) {
}