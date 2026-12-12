package com.tanietravel.tanie_travel_backend.dto;

import com.tanietravel.tanie_travel_backend.enums.TravelRequestStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record TravelRequestResponse(
        Long id,
        Long customerId,
        String customerFirstName,
        String customerLastName,
        Long destinationId,
        String destinationName,
        Long departureCityId,
        String departureCityName,
        LocalDate departureDateFrom,
        LocalDate departureDateTo,
        Integer nightsFrom,
        Integer nightsTo,
        Integer adults,
        Integer children,
        BigDecimal maxPrice,
        String comment,
        String agentComment,
        TravelRequestStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}