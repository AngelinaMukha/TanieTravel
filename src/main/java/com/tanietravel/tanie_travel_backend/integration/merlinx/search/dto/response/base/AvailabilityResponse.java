package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AvailabilityResponse {
    private String base;

    private String message;
}