package com.tanietravel.tanie_travel_backend.mapper;


import com.tanietravel.tanie_travel_backend.dto.CatalogOptionResponse;
import com.tanietravel.tanie_travel_backend.entity.DepartureCity;
import com.tanietravel.tanie_travel_backend.entity.Destination;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CatalogOptionMapper {

    CatalogOptionResponse toResponse(DepartureCity departureCity);
    CatalogOptionResponse toResponse(Destination destination);

}