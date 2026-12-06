package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SearchBase {
    @JsonProperty("ParticipantsList")
    private List<Participant> participantsList;

    @JsonProperty("Availability")
    private List<String> availability;

    @JsonProperty("StartDate")
    private StartDateRange startDate;

    @JsonProperty("Currency")
    private String currency;

    @JsonProperty("ComponentsCombinations")
    private List<List<String>> componentsCombinations;

    @JsonProperty("Operator")
    private List<String> operator;

    @JsonProperty("DepartureLocation")
    private LocationCondition departureLocation;

    @JsonProperty("DestinationLocation")
    private LocationCondition destinationLocation;

    @JsonProperty("NightsBeforeReturn")
    private NightsRange nightsBeforeReturn;

}