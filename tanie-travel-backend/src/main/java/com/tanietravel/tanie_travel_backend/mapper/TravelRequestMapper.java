package com.tanietravel.tanie_travel_backend.mapper;

import com.tanietravel.tanie_travel_backend.dto.TravelRequestResponse;
import com.tanietravel.tanie_travel_backend.entity.TravelRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TravelRequestMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerFirstName", source = "customer.firstName")
    @Mapping(target = "customerLastName", source = "customer.lastName")
    @Mapping(target = "destinationId", source = "destination.id")
    @Mapping(target = "destinationName", source = "destination.name")
    @Mapping(target = "departureCityId", source = "departureCity.id")
    @Mapping(target = "departureCityName", source = "departureCity.name")
    TravelRequestResponse toResponse(TravelRequest travelRequest);

}