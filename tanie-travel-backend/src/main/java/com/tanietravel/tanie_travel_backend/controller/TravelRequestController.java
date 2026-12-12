package com.tanietravel.tanie_travel_backend.controller;

import com.tanietravel.tanie_travel_backend.dto.CreateTravelRequest;
import com.tanietravel.tanie_travel_backend.dto.TravelOfferResponse;
import com.tanietravel.tanie_travel_backend.dto.TravelRequestResponse;
import com.tanietravel.tanie_travel_backend.dto.UpdateTravelRequest;
import com.tanietravel.tanie_travel_backend.service.TravelRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travel-requests")
@RequiredArgsConstructor
public class TravelRequestController {

    private final TravelRequestService travelRequestService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TravelRequestResponse createRequest(@RequestParam Long userId, @Valid @RequestBody CreateTravelRequest request) {
        return travelRequestService.createRequest(userId, request);
    }

    @GetMapping
    public List<TravelRequestResponse> getRequests(@RequestParam Long userId) {
        return travelRequestService.getRequests(userId);
    }

    @GetMapping("/{requestId}")
    public TravelRequestResponse getRequest(
            @RequestParam Long userId,
            @PathVariable Long requestId) {
        return travelRequestService.getRequest(userId, requestId);
    }

    @GetMapping("/{requestId}/offers")
    public List<TravelOfferResponse> getRecommendedOffers(
            @RequestParam Long userId,
            @PathVariable Long requestId) {
        return travelRequestService.getRecommendedOffers(userId, requestId);
    }

    @PostMapping("/{requestId}/offers/{offerId}")
    @ResponseStatus(HttpStatus.CREATED)
    public TravelOfferResponse recommendOffer(
            @RequestParam Long userId,
            @PathVariable Long requestId,
            @PathVariable Long offerId) {
        return travelRequestService.recommendOffer(userId, requestId, offerId);
    }

    @DeleteMapping("/{requestId}/offers/{offerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeRecommendedOffer(
            @RequestParam Long userId,
            @PathVariable Long requestId,
            @PathVariable Long offerId) {
        travelRequestService.removeRecommendedOffer(userId, requestId, offerId);
    }

    @PatchMapping("/{requestId}")
    public TravelRequestResponse updateRequest(
            @RequestParam Long userId,
            @PathVariable Long requestId,
            @RequestBody UpdateTravelRequest request) {
        return travelRequestService.updateRequest(userId, requestId, request);
    }
}