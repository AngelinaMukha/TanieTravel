package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.integration.merlinx.MerlinxAuthClient;
import com.tanietravel.tanie_travel_backend.integration.merlinx.MerlinxTravelClient;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request.MerlinxTravelSearchRequest;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxOfferResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxTravelSearchResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.OfferListItem;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchCriteria;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchRequestFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class MerlinxSyncService {

    private final MerlinxOfferPersistenceService offerPersistenceService;
    private final MerlinxAuthClient authClient;
    private final MerlinxTravelClient travelClient;
    private final MerlinxSearchRequestFactory requestFactory;
    private final MerlinxSyncCriteriaProvider criteriaProvider;
    private final LogicalOfferKeyGenerator logicalOfferKeyGenerator;

    public void syncAll() {
        String token = authClient.getToken().token();

        for (MerlinxSearchCriteria criteria : criteriaProvider.getCriteria()) {
            sync(criteria, token);
        }
    }

    public void sync(MerlinxSearchCriteria criteria) {
        String token = authClient.getToken().token();
        sync(criteria, token);
    }

    public void sync(MerlinxSearchCriteria criteria, String token) {
        String previousPageBookmark = null;
        boolean more;
        int numberOfPages = 0;

        Map<String, MerlinxOfferResponse> cheapestOffers = new LinkedHashMap<>();

        do {
            MerlinxTravelSearchRequest request = requestFactory.create(criteria, previousPageBookmark);

            log.info("Requesting MerlinX page {} for destination {}",
                    numberOfPages + 1,
                    criteria.destinationLocationId()
            );

            MerlinxTravelSearchResponse response = travelClient.search(token, request);

            if (!isResponseValid(response)) {
                return;
            }

            collectCheapestOffers(cheapestOffers, response.getOfferList().getItems(), criteria);

            more = Boolean.TRUE.equals(response.getOfferList().getMore());
            previousPageBookmark = response.getOfferList().getPageBookmark();

            if (more && (previousPageBookmark == null || previousPageBookmark.isBlank())) {
                throw new IllegalStateException("MerlinX returned more=true without pageBookmark");
            }

            numberOfPages++;

        } while (numberOfPages<=3);
//TODO change when it's not mock tests vertion to: while (more);
        persistOffers(cheapestOffers, criteria);

        log.info("Sync finished. Destination: {}, pages: {}, unique offers: {}",
                criteria.destinationLocationId(),
                numberOfPages,
                cheapestOffers.size()
        );
    }

    private void collectCheapestOffers(Map<String, MerlinxOfferResponse> cheapestOffers, Map<String, OfferListItem> items, MerlinxSearchCriteria criteria) {

        for (OfferListItem item : items.values()) {
            if (item == null || item.getOffer() == null) {
                continue;
            }

            MerlinxOfferResponse offer = item.getOffer();
            BigDecimal candidatePrice = getPrice(offer);

            if (candidatePrice == null) {
                continue;
            }

            String logicalOfferKey = logicalOfferKeyGenerator.generate(offer, criteria);
            MerlinxOfferResponse currentOffer = cheapestOffers.get(logicalOfferKey);

            if (currentOffer == null) {
                cheapestOffers.put(logicalOfferKey, offer);
                continue;
            }

            BigDecimal currentPrice = getPrice(currentOffer);

            if (currentPrice == null || candidatePrice.compareTo(currentPrice) < 0) {
                cheapestOffers.put(logicalOfferKey, offer);
            }
        }
    }

    private BigDecimal getPrice(MerlinxOfferResponse offer) {
        if (offer.getBase() == null || offer.getBase().getPrice() == null
                || offer.getBase().getPrice().getTotal() == null
                || offer.getBase().getPrice().getTotal().getAmount() == null) {
            return null;
        }

        String amount = offer.getBase()
                .getPrice()
                .getTotal()
                .getAmount();

        return amount.isBlank() ? null : new BigDecimal(amount);

    }

    private void persistOffers(Map<String, MerlinxOfferResponse> cheapestOffers, MerlinxSearchCriteria criteria) {
        for (MerlinxOfferResponse offer : cheapestOffers.values()) {
            offerPersistenceService.persist(offer, criteria);
        }
    }

    private boolean isResponseValid(MerlinxTravelSearchResponse response) {
        return response != null
                && response.getOfferList() != null
                && response.getOfferList().getItems() != null;
    }
}