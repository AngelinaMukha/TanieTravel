package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AirportResponse {
    @JsonProperty("Code")
    private String code;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Date")
    private LocalDate date;

    @JsonProperty("Time")
    private LocalTime time;

}