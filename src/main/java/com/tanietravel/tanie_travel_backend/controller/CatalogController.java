package com.tanietravel.tanie_travel_backend.controller;

import com.tanietravel.tanie_travel_backend.dto.CatalogOptionResponse;
import com.tanietravel.tanie_travel_backend.service.CatalogService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/catalog")
@RequiredArgsConstructor
public class CatalogController {

    private final CatalogService catalogService;

    @GetMapping("/departure-cities")
    public List<CatalogOptionResponse> getDepartureCities() {
        return catalogService.getDepartureCities();
    }

    @GetMapping("/destinations")
    public List<CatalogOptionResponse> getDestinations() {
        return catalogService.getDestinations();
    }
}