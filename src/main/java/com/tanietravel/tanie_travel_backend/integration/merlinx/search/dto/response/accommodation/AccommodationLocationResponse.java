package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.List;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccommodationLocationResponse {

    @JsonProperty("Coords")
    private List<Double> coords;
}