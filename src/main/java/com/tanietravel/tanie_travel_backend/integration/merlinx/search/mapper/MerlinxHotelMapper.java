package com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper;

import com.tanietravel.tanie_travel_backend.entity.Hotel;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation.AccommodationResponse;
import org.mapstruct.*;

import java.math.BigDecimal;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerlinxHotelMapper {
    @BeanMapping(ignoreByDefault = true,
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "name", source = "name")
    @Mapping(target = "stars", source = "category")
    @Mapping(target = "rating", source = "rating")
    @Mapping(target = "thumbnailUrl", source = "thumbUrl")
    void update(
            AccommodationResponse source,
            @MappingTarget Hotel target
    );

    @AfterMapping
    default void mapCoordinates(AccommodationResponse source, @MappingTarget Hotel target) {
        if (!hasCoordinates(source)) {
            return;
        }
        target.setLatitude(
                BigDecimal.valueOf(source.getLocation().getCoords().get(0))
        );
        target.setLongitude(
                BigDecimal.valueOf(source.getLocation().getCoords().get(1))
        );
    }

    private boolean hasCoordinates(AccommodationResponse source) {
        return source.getLocation() != null
                && source.getLocation().getCoords() != null
                && source.getLocation().getCoords().size() >= 2
                && source.getLocation().getCoords().get(0) != null
                && source.getLocation().getCoords().get(1) != null;
    }

}