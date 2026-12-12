package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
public class SearchConditions {
    @NonNull
    @JsonProperty("Base")
    private SearchBase base;
}