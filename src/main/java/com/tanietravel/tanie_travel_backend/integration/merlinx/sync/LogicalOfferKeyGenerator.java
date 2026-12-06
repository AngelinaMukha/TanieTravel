package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxOfferResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation.AccommodationResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base.BaseResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchCriteria;
import com.tanietravel.tanie_travel_backend.util.HashUtils;
import org.springframework.stereotype.Component;

@Component
public class LogicalOfferKeyGenerator {

    public String generate(MerlinxOfferResponse response, MerlinxSearchCriteria criteria) {
        BaseResponse base = response.getBase();
        AccommodationResponse accommodation = response.getAccommodation();

        String value = String.join("|",
                String.valueOf(accommodation.getXCode().getId()),
                base.getDepartureLocation().getId(),
                base.getStartDate().toString(),
                base.getReturnDate().toString(),
                String.valueOf(criteria.adults()),
                String.valueOf(criteria.children()),
                String.valueOf(accommodation.getXService().getId())
        );

        return HashUtils.sha256(value);
    }
}