package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.exception.ResourceNotFoundException;
import com.tanietravel.tanie_travel_backend.repository.PriceRecordRepository;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TravelOfferSynchronizationService {
    private final TravelOfferRepository travelOfferRepository;
    private final PriceRecordRepository priceRecordRepository;

    public TravelOfferSynchronizationService(TravelOfferRepository travelOfferRepository, PriceRecordRepository priceRecordRepository) {
        this.travelOfferRepository = travelOfferRepository;
        this.priceRecordRepository = priceRecordRepository;
    }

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

        PriceRecord priceRecord = new PriceRecord();
        priceRecord.setTravelOffer(offer);
        priceRecord.setPrice(newPrice);
        priceRecordRepository.save(priceRecord);

        return true;

    }
}