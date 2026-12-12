package com.tanietravel.tanie_travel_backend.dto;

import java.util.List;

public record TravelOfferDetailsResponse(TravelOfferResponse offer, List<FlightSegmentResponse> flightSegments) {

}
