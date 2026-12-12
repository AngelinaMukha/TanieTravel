package com.tanietravel.tanie_travel_backend.mapper;

import com.tanietravel.tanie_travel_backend.dto.TravelOfferResponse;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TravelOfferMapper {

    @Mapping(target = "hotelId", source = "hotel.id")
    @Mapping(target = "hotelName", source = "hotel.name")
    @Mapping(target = "hotelStars", source = "hotel.stars")
    @Mapping(target = "hotelRating", source = "hotel.rating")
    @Mapping(target = "destinationId", source = "hotel.destination.id")
    @Mapping(target = "destinationName", source = "hotel.destination.name")
    @Mapping(target = "countryName", source = "hotel.destination.country.name")
    @Mapping(target = "departureCityId", source = "departureCity.id")
    @Mapping(target = "departureCityName", source = "departureCity.name")
    @Mapping(target = "tourOperatorId", source = "tourOperator.id")
    @Mapping(target = "tourOperatorName", source = "tourOperator.name")
    @Mapping(target = "mealTypeId", source = "mealType.id")
    @Mapping(target = "mealTypeName", source = "mealType.name")
    @Mapping(target = "hotelThumbnailUrl", source = "hotel.thumbnailUrl")
    TravelOfferResponse toResponse(TravelOffer offer);
}