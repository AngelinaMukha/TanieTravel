package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.util.List;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class FlightResponse {

    @JsonProperty("Out")
    private List<FlightPartResponse> out;

    @JsonProperty("Ret")
    private List<FlightPartResponse> ret;

    @JsonProperty("AirlineType")
    private String airlineType;

    @JsonProperty("Luggage")
    private String luggage;

    @JsonProperty("Stops")
    private String stops;

    @JsonProperty("SeatMapAvailable")
    private Boolean seatMapAvailable;

}