package com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper;

import com.tanietravel.tanie_travel_backend.entity.FlightSegment;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightPartResponse;
import org.mapstruct.*;

import java.time.LocalDateTime;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerlinxFlightMapper {

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "departureAirportCode", source = "departure.code")
    @Mapping(target = "arrivalAirportCode", source = "destination.code")
    @Mapping(target = "airlineCode", source = "airline.code")
    @Mapping(target = "flightNumber", source = "flightNo")
    FlightSegment map(FlightPartResponse source);

    @AfterMapping
    default void mapDateTimes(FlightPartResponse source, @MappingTarget FlightSegment flightSegment) {

        if (source.getDeparture() != null && source.getDeparture().getDate() != null
                && source.getDeparture().getTime() != null) {

            flightSegment.setDepartureAt(LocalDateTime.of(
                    source.getDeparture().getDate(),
                    source.getDeparture().getTime()
            ));
        }

        if (source.getDestination() != null && source.getDestination().getDate() != null
                && source.getDestination().getTime() != null) {

            flightSegment.setArrivalAt(LocalDateTime.of(
                        source.getDestination().getDate(),
                        source.getDestination().getTime()
            ));
        }

    }
}