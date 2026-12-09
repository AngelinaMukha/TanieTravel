package com.tanietravel.tanie_travel_backend.controller;

import com.tanietravel.tanie_travel_backend.dto.HotOfferResponse;
import com.tanietravel.tanie_travel_backend.dto.OfferSearchCriteria;
import com.tanietravel.tanie_travel_backend.dto.TravelOfferDetailsResponse;
import com.tanietravel.tanie_travel_backend.dto.TravelOfferResponse;
import com.tanietravel.tanie_travel_backend.enums.OfferSort;
import com.tanietravel.tanie_travel_backend.service.TravelOfferService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/offers")
public class TravelOfferController {
    private final TravelOfferService travelOfferService;

    @GetMapping("/{offerId}")
    public TravelOfferDetailsResponse getOfferById(@PathVariable Long offerId) {
        return travelOfferService.getTravelOfferById(offerId);
    }

    @GetMapping("/hot")
    public List<HotOfferResponse> getHotOffers() {
        return travelOfferService.getHotOffers();
    }

    @GetMapping
    public Page<TravelOfferResponse> getAllActiveOffers(
            @RequestParam(required = false)
            Long departureCityId,

            @RequestParam(required = false)
            Long destinationId,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate departureFrom,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate departureTo,

            @RequestParam(required = false)
            Integer nights,

            @RequestParam(required = false)
            Integer adults,

            @RequestParam(required = false)
            Integer children,

            @RequestParam(required = false)
            BigDecimal minPrice,

            @RequestParam(required = false)
            BigDecimal maxPrice,

            @RequestParam(required = false)
            Integer minHotelStars,

            @RequestParam(required = false)
            BigDecimal minHotelRating,

            @RequestParam(required = false)
            Long tourOperatorId,

            @RequestParam(required = false)
            Long mealTypeId,

            @RequestParam(defaultValue = "NEWEST") OfferSort sort,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {

        OfferSearchCriteria criteria = new OfferSearchCriteria(
                departureCityId,
                destinationId,
                departureFrom,
                departureTo,
                nights,
                adults,
                children,
                minPrice,
                maxPrice,
                minHotelStars,
                minHotelRating,
                tourOperatorId,
                mealTypeId
        );

        return travelOfferService.getAllActiveOffers(criteria, sort, page, size);
    }
}