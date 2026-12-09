package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.entity.OfferPriceProfile;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.entity.TravelPath;
import com.tanietravel.tanie_travel_backend.enums.OfferAvailabilityStatus;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxOfferResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.accommodation.AccommodationResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.base.BaseResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchCriteria;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper.MerlinxTravelOfferMapper;
import com.tanietravel.tanie_travel_backend.integration.merlinx.sync.model.MerlinxCatalogEntities;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import com.tanietravel.tanie_travel_backend.service.OfferPriceProfileService;
import com.tanietravel.tanie_travel_backend.service.PriceHistoryService;
import com.tanietravel.tanie_travel_backend.util.ConversionUtils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MerlinxOfferPersistenceService {

    private final MerlinxCatalogPersistenceService catalogPersistenceService;
    private final MerlinxTravelPathPersistenceService travelPathPersistenceService;

    private final LogicalOfferKeyGenerator logicalOfferKeyGenerator;
    private final TravelOfferRepository travelOfferRepository;

    private final MerlinxTravelOfferMapper travelOfferMapper;

    private final PriceHistoryService priceHistoryService;
    private final OfferPriceProfileService offerPriceProfileService;

    @Transactional
    public void persist(MerlinxOfferResponse response, MerlinxSearchCriteria criteria) {
        MerlinxCatalogEntities catalog = catalogPersistenceService.resolve(response);
        TravelPath travelPath = travelPathPersistenceService.resolve(response.getTransport());

        String logicalOfferKey = logicalOfferKeyGenerator.generate(response, criteria);

        TravelOffer travelOffer = travelOfferRepository
                .findByLogicalOfferKey(logicalOfferKey)
                .orElseGet(TravelOffer::new);

        updateTravelOffer(travelOffer, response, catalog, travelPath, criteria, logicalOfferKey);

        OfferPriceProfile profile = offerPriceProfileService.getOrCreateFor(travelOffer);
        travelOffer.setOfferPriceProfile(profile);

        TravelOffer savedOffer = travelOfferRepository.save(travelOffer);

        priceHistoryService.recordPrice(savedOffer);
    }

    private void updateTravelOffer(TravelOffer travelOffer, MerlinxOfferResponse response, MerlinxCatalogEntities catalog,
                                   TravelPath travelPath, MerlinxSearchCriteria criteria, String logicalOfferKey) {
        BaseResponse base = response.getBase();
        AccommodationResponse accommodation = response.getAccommodation();

        travelOfferMapper.update(response, travelOffer);
        travelOffer.setExternalId(base.getOfferId());
        travelOffer.setLogicalOfferKey(logicalOfferKey);
        travelOffer.setHotel(catalog.hotel());
        travelOffer.setDepartureCity(catalog.departureCity());
        travelOffer.setTourOperator(catalog.tourOperator());
        travelOffer.setMealType(catalog.mealType());
        travelOffer.setTravelPath(travelPath);

        travelOffer.setAdults(criteria.adults());
        travelOffer.setChildren(criteria.children());

        String availability = base.getAvailability() != null
                ? base.getAvailability().getBase()
                : null;

        travelOffer.setAvailabilityStatus(OfferAvailabilityStatus.fromValue(availability));

        travelOffer.setAvailablePlaces(ConversionUtils.toIntegerOrNull(accommodation.getAvailableRoomsCount()));

        travelOffer.setActive(true);
        travelOffer.setLastSeenAt(LocalDateTime.now());
    }

}