package com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper;

import com.tanietravel.tanie_travel_backend.entity.TravelPath;
import com.tanietravel.tanie_travel_backend.enums.AirlineType;
import com.tanietravel.tanie_travel_backend.enums.CurrencyCode;
import com.tanietravel.tanie_travel_backend.enums.YesNoUnknown;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightResponse;
import org.mapstruct.*;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerlinxTravelPathMapper {

    @BeanMapping(ignoreByDefault = true,
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "airlineType", source = "airlineType")
    @Mapping(target = "luggage", source = "luggage")
    @Mapping(target = "stops", source = "stops")
    @Mapping(target = "seatMapAvailable", source = "seatMapAvailable")
    void update(FlightResponse source, @MappingTarget TravelPath target);

    default AirlineType mapAirlineType(String value) {
        return AirlineType.fromValue(value);
    }

    default YesNoUnknown mapYesNoUnknown(String value) {
        return YesNoUnknown.fromValue(value);
    }

}