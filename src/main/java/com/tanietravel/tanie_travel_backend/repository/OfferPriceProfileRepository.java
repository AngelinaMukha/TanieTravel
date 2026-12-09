package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.DepartureCity;
import com.tanietravel.tanie_travel_backend.entity.Hotel;
import com.tanietravel.tanie_travel_backend.entity.MealType;
import com.tanietravel.tanie_travel_backend.entity.OfferPriceProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OfferPriceProfileRepository extends JpaRepository<OfferPriceProfile, Long> {

    Optional<OfferPriceProfile> findByHotelAndDepartureCityAndMealTypeAndNightsAndAdultsAndChildren(
            Hotel hotel,
            DepartureCity departureCity,
            MealType mealType,
            Integer nights,
            Integer adults,
            Integer children);
}