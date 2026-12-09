package com.tanietravel.tanie_travel_backend.dto;

import com.tanietravel.tanie_travel_backend.enums.HotOfferPriceStatus;

import java.math.BigDecimal;

public record HotOfferResponse(
        TravelOfferResponse offer,
        BigDecimal historicalMinPrice,
        BigDecimal differenceFromMinimumPercent,
        HotOfferPriceStatus priceStatus
) {
}