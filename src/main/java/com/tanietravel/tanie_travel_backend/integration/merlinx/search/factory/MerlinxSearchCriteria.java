package com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record MerlinxSearchCriteria(
        LocalDate departureFrom,
        LocalDate departureTo,
        Integer adults,
        Integer children,
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String currency,
        List<String> operators,
        String departureLocationId,
        String destinationLocationId,
        Integer nightsMin,
        Integer nightsMax
) {
}