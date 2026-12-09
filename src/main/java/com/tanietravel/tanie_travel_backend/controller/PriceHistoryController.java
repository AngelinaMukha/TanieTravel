package com.tanietravel.tanie_travel_backend.controller;

import com.tanietravel.tanie_travel_backend.dto.PriceRecordResponse;
import com.tanietravel.tanie_travel_backend.service.PriceHistoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/offers")
public class PriceHistoryController {

    private final PriceHistoryService priceHistoryService;

    public PriceHistoryController(PriceHistoryService priceHistoryService) {
        this.priceHistoryService = priceHistoryService;
    }

    @GetMapping("/{offerId}/price-history")
    public List<PriceRecordResponse> getPriceHistory(@PathVariable Long offerId) {
        return priceHistoryService.getPriceHistory(offerId);
    }
}