package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FilterConditions {
    @JsonProperty("Content")
    private ContentFilter content;

    @JsonProperty("Base")
    private FilterBase base;
}