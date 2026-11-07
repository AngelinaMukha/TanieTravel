package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.common.IntIdNameResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.common.StringIdNameResponse;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class BaseResponse {

    @JsonProperty("OfferId")
    private String offerId;

    @JsonProperty("ObjectId")
    private String objectId;

    @JsonProperty("Operator")
    private String operator;

    @JsonProperty("OperatorDesc")
    private String operatorDesc;

    @JsonProperty("Price")
    private OfferPriceResponse price;

    @JsonProperty("Availability")
    private AvailabilityResponse availability;

    @JsonProperty("StartDate")
    private LocalDate startDate;

    @JsonProperty("ReturnDate")
    private LocalDate returnDate;

    @JsonProperty("NightsBeforeReturn")
    private Integer nightsBeforeReturn;

    @JsonProperty("DepartureLocation")
    private StringIdNameResponse departureLocation;

    @JsonProperty("DestinationLocation")
    private StringIdNameResponse destinationLocation;

    @JsonProperty("XCountry")
    private CountryResponse country;

    @JsonProperty("XRegion")
    private StringIdNameResponse region;

    @JsonProperty("XCity")
    private StringIdNameResponse city;

    @JsonProperty("XCode")
    private IntIdNameResponse xCode;

    @JsonProperty("ThumbUrl")
    private String thumbUrl;
}