package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.PriceRecordResponse;
import com.tanietravel.tanie_travel_backend.entity.OfferPriceProfile;
import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.mapper.PriceRecordMapper;
import com.tanietravel.tanie_travel_backend.repository.OfferPriceProfileRepository;
import com.tanietravel.tanie_travel_backend.repository.PriceRecordRepository;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PriceHistoryService {

    private final PriceRecordRepository priceRecordRepository;
    private final OfferPriceProfileRepository offerPriceProfileRepository;
    private final TravelOfferRepository travelOfferRepository;
    private final PriceRecordMapper priceRecordMapper;

    @Transactional
    public void recordPrice(TravelOffer offer) {
        OfferPriceProfile profile = offer.getOfferPriceProfile();

        Optional<PriceRecord> cheapestRecord = priceRecordRepository.findByOfferPriceProfileIdAndDepartureDate(profile.getId(), offer.getDepartureDate());

        PriceRecord priceRecord = new PriceRecord();

        if (cheapestRecord.isPresent()) {
            priceRecord = cheapestRecord.get();

            if (priceRecord.getPrice().compareTo(offer.getPrice()) <= 0) {
                return;
            }
        } else {
            priceRecord.setOfferPriceProfile(profile);
            priceRecord.setDepartureDate(offer.getDepartureDate());

            profile.setPriceRecordsCount(profile.getPriceRecordsCount() + 1);
        }

        priceRecord.setPrice(offer.getPrice());
        priceRecord.setRecordedAt(LocalDateTime.now());

        priceRecordRepository.save(priceRecord);

        updateProfileStatistics(profile, offer.getPrice());
    }

    @Transactional(readOnly = true)
    public List<PriceRecordResponse> getPriceHistory(Long travelOfferId) {
        TravelOffer offer = travelOfferRepository.findById(travelOfferId).orElseThrow(
                () -> new EntityNotFoundException("Travel offer not found: " + travelOfferId)
        );

        Long profileId = offer.getOfferPriceProfile().getId();

        List<PriceRecord> records = priceRecordRepository.findByOfferPriceProfileIdOrderByDepartureDateAsc(profileId);

        List<PriceRecordResponse> response = new ArrayList<>();

        for (PriceRecord record : records) {
            response.add(priceRecordMapper.toResponse(record));
        }

        return response;
    }

    private void updateProfileStatistics(OfferPriceProfile profile, BigDecimal newPrice) {
        if (profile.getMinPriceAllTime() == null || newPrice.compareTo(profile.getMinPriceAllTime()) < 0) {
            profile.setMinPriceAllTime(newPrice);
        }

        offerPriceProfileRepository.save(profile);
    }
}