package com.tanietravel.tanie_travel_backend.controller;

import com.tanietravel.tanie_travel_backend.dto.TravelOfferResponse;
import com.tanietravel.tanie_travel_backend.service.TravelOfferService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/offers")
public class TravelOfferController {
    private final TravelOfferService travelOfferService;

    public TravelOfferController(TravelOfferService travelOfferService) {
        this.travelOfferService = travelOfferService;
    }

    @GetMapping
    public List<TravelOfferResponse> getAllActiveOffers() {
        return travelOfferService.getAllActiveOffers();
    }

}