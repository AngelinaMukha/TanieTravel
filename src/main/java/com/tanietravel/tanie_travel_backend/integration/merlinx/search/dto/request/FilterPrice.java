package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FilterPrice {

    @JsonProperty("FirstPerson")
    private FilterPriceRange firstPerson;

}