package com.tanietravel.tanie_travel_backend.integration.merlinx.sync.model;

import com.tanietravel.tanie_travel_backend.entity.Country;
import com.tanietravel.tanie_travel_backend.entity.DepartureCity;
import com.tanietravel.tanie_travel_backend.entity.Destination;
import com.tanietravel.tanie_travel_backend.entity.Hotel;
import com.tanietravel.tanie_travel_backend.entity.MealType;
import com.tanietravel.tanie_travel_backend.entity.TourOperator;

public record MerlinxCatalogEntities(
        Country country,
        Destination destination,
        Hotel hotel,
        DepartureCity departureCity,
        TourOperator tourOperator,
        MealType mealType
) {
}