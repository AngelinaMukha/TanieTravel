package com.tanietravel.tanie_travel_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record PriceRecordResponse(BigDecimal price, LocalDate departureDate, LocalDateTime recordedAt) {
}