package com.tanietravel.tanie_travel_backend.mapper;

import com.tanietravel.tanie_travel_backend.dto.PriceRecordResponse;
import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PriceRecordMapper {

    PriceRecordResponse toResponse(PriceRecord priceRecord);

}