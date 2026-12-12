package com.tanietravel.tanie_travel_backend.dto;

import com.tanietravel.tanie_travel_backend.enums.TravelRequestStatus;

public record UpdateTravelRequest(TravelRequestStatus status, String agentComment) {
}