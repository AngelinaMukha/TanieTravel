package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.entity.OfferPriceProfile;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.repository.OfferPriceProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class OfferPriceProfileService {

    private final OfferPriceProfileRepository offerPriceProfileRepository;

    @Transactional
    public OfferPriceProfile getOrCreateFor(TravelOffer offer) {
        //as nights are not yet in the offer db, as they are calculated by SQL automatically for offer
        int nights = Math.toIntExact(ChronoUnit.DAYS.between(offer.getDepartureDate(), offer.getReturnDate()));

        return offerPriceProfileRepository.findByHotelAndDepartureCityAndMealTypeAndNightsAndAdultsAndChildren(
                offer.getHotel(),
                offer.getDepartureCity(),
                offer.getMealType(),
                nights,
                offer.getAdults(),
                offer.getChildren()
        ).orElseGet(() -> createProfile(offer, nights));
    }

    private OfferPriceProfile createProfile(TravelOffer offer, int nights) {
        OfferPriceProfile profile = new OfferPriceProfile();

        profile.setHotel(offer.getHotel());
        profile.setDepartureCity(offer.getDepartureCity());
        profile.setMealType(offer.getMealType());
        profile.setNights(nights);
        profile.setAdults(offer.getAdults());
        profile.setChildren(offer.getChildren());
        profile.setPriceRecordsCount(0L);

        return offerPriceProfileRepository.save(profile);
    }

}