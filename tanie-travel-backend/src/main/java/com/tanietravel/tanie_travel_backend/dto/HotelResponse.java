package com.tanietravel.tanie_travel_backend.dto;


import java.math.BigDecimal;

public record HotelResponse(
        Long id,
        String name,
        Integer stars,
        BigDecimal rating,
        String destination,
        String country
) {
}