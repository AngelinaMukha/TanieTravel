package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.PriceHistoryResponse;
import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.repository.PriceRecordRepository;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PriceHistoryService {

    private final PriceRecordRepository priceRecordRepository;
    private final TravelOfferRepository travelOfferRepository;

    public PriceHistoryService(
            PriceRecordRepository priceRecordRepository,
            TravelOfferRepository travelOfferRepository
    ) {
        this.priceRecordRepository = priceRecordRepository;
        this.travelOfferRepository = travelOfferRepository;
    }

    @Transactional(readOnly = true)
    public List<PriceHistoryResponse> getPriceHistory(Long travelOfferId) {

        if (travelOfferId == null || !travelOfferRepository.existsById(travelOfferId)) {
            throw new IllegalArgumentException("Travel offer not found: " + travelOfferId);
        }

        return priceRecordRepository
                .findByTravelOfferIdOrderByRecordedAtAsc(travelOfferId)
                .stream()
                .map(record -> new PriceHistoryResponse(
                        record.getPrice(),
                        record.getRecordedAt()
                ))
                .toList();
    }

    public void recordIfChanged(TravelOffer travelOffer, BigDecimal previousPrice) {
        BigDecimal currentPrice = travelOffer.getPrice();

        if(isPriceUnchanged(currentPrice, previousPrice)) return;

        PriceRecord priceRecord = new PriceRecord();
        priceRecord.setTravelOffer(travelOffer);
        priceRecord.setPrice(currentPrice);
        priceRecord.setRecordedAt(LocalDateTime.now());

        priceRecordRepository.save(priceRecord);
    }

    private boolean isPriceUnchanged(BigDecimal currentPrice, BigDecimal previousPrice){
        return currentPrice == null || (previousPrice != null && previousPrice.compareTo(currentPrice) == 0);
    }

}