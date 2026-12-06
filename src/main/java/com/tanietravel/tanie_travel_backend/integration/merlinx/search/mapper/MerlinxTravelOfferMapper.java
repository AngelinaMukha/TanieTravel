package com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper;

import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.enums.CurrencyCode;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxOfferResponse;
import com.tanietravel.tanie_travel_backend.util.ConversionUtils;
import org.mapstruct.*;

import java.math.BigDecimal;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface MerlinxTravelOfferMapper {

    @BeanMapping(ignoreByDefault = true, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "departureDate", source = "base.startDate")
    @Mapping(target = "returnDate", source = "base.returnDate")
    @Mapping(target = "price", source = "base.price.total.amount")
    @Mapping(target = "roomType", source = "accommodation.room.name")
    @Mapping(target = "currency", source = "base.price.total.currency")
    void update(MerlinxOfferResponse source, @MappingTarget TravelOffer target);

    default BigDecimal mapPrice(String value) {
        return ConversionUtils.toBigDecimalOrNull(value);
    }

    default CurrencyCode mapCurrency(String value) {
        return CurrencyCode.fromValue(value);
    }
}