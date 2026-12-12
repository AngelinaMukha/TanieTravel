package com.tanietravel.tanie_travel_backend.dto;

import com.tanietravel.tanie_travel_backend.enums.FlightDirection;

import java.time.LocalDateTime;

public record FlightSegmentResponse(
        Long id,
        FlightDirection direction,
        Integer segmentOrder,
        String departureAirportCode,
        String arrivalAirportCode,
        LocalDateTime departureAt,
        LocalDateTime arrivalAt,
        String airlineCode,
        String flightNumber
) {
}