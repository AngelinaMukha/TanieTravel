package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class CountryResponse {

    @JsonProperty("Id")
    private String id;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("IsoCode")
    private String isoCode;
}