package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation.AccommodationResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base.BaseResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.TransportResponse;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class MerlinxOfferResponse {

    @JsonProperty("Base")
    private BaseResponse base;

    @JsonProperty("Accommodation")
    private AccommodationResponse accommodation;

    @JsonProperty("Transport")
    private TransportResponse transport;

}