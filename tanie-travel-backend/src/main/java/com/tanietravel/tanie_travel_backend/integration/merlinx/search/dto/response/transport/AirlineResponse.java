package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AirlineResponse {

    @JsonProperty("Code")
    private String code;

    @JsonProperty("Name")
    private String name;
}