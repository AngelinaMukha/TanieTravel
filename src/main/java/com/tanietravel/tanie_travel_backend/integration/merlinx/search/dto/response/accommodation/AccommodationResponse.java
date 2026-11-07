package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.common.IntIdNameResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.common.StringIdNameResponse;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccommodationResponse {

    @JsonProperty("XCode")
    private IntIdNameResponse xCode;

    @JsonProperty("Code")
    private String code;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Category")
    private BigDecimal category;

    @JsonProperty("Rating")
    private BigDecimal rating;

    @JsonProperty("Room")
    private StringIdNameResponse room;

    @JsonProperty("Service")
    private StringIdNameResponse service;

    @JsonProperty("XService")
    private IntIdNameResponse xService;

    @JsonProperty("AvailableRoomsCount")
    private String availableRoomsCount;

    @JsonProperty("Location")
    private AccommodationLocationResponse location;

    @JsonProperty("ThumbUrl")
    private String thumbUrl;
}