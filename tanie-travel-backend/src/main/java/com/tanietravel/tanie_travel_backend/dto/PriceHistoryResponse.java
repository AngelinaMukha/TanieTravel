package com.tanietravel.tanie_travel_backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PriceHistoryResponse(BigDecimal price, LocalDateTime recordedAt) {
}