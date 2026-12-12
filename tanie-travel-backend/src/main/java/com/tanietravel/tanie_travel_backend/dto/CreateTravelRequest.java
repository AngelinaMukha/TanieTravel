package com.tanietravel.tanie_travel_backend.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateTravelRequest(
        @NotNull
        Long destinationId,

        @NotNull
        Long departureCityId,

        @NotNull
        @FutureOrPresent
        LocalDate departureDateFrom,

        @NotNull
        LocalDate departureDateTo,

        @NotNull
        @Positive
        Integer nightsFrom,

        @NotNull
        @Positive
        Integer nightsTo,

        @NotNull
        @Positive
        Integer adults,

        @NotNull
        @PositiveOrZero
        Integer children,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 8, fraction = 2)
        BigDecimal maxPrice,

        String comment

) {
}