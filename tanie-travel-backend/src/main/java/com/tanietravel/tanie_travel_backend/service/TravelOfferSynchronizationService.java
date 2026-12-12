package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.exception.ResourceNotFoundException;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TravelOfferSynchronizationService {

    private final TravelOfferRepository travelOfferRepository;
    private final PriceHistoryService priceHistoryService;

//    we already know which external MerlinX offer this is so Update only its price if the price changed
    @Transactional
    public boolean synchronizePrice(String externalId, BigDecimal newPrice) {
        TravelOffer offer = travelOfferRepository
                .findByExternalId(externalId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Travel offer not found with externalId: " + externalId)
                );

        if (offer.getPrice().compareTo(newPrice) == 0) {
            return false;
        }
        offer.setPrice(newPrice);

        travelOfferRepository.save(offer);
        priceHistoryService.recordPrice(offer);

        return true;
    }
}