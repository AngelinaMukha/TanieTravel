package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class FlightPartResponse {

    @JsonProperty("Departure")
    private AirportResponse departure;

    @JsonProperty("Destination")
    private AirportResponse destination;

    @JsonProperty("FlightNo")
    private String flightNo;

    @JsonProperty("Airline")
    private AirlineResponse airline;
}