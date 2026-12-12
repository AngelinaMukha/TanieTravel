package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OfferPriceResponse {
    @JsonProperty("FirstPerson")
    private MoneyResponse firstPerson;

    @JsonProperty("Total")
    private MoneyResponse total;
}