package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StartDateRange {

    @JsonProperty("Min")
    private String min;

    @JsonProperty("Max")
    private String max;
}