package com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory;

import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request.*;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class MerlinxSearchRequestFactory {

    public MerlinxTravelSearchRequest create(MerlinxSearchCriteria criteria) {
        return create(criteria, null);
    }

    public MerlinxTravelSearchRequest create(MerlinxSearchCriteria criteria, String previousPageBookmark) {
        return MerlinxTravelSearchRequest.builder()
                .conditions(buildConditions(criteria))
                .views(buildViews(previousPageBookmark))
                .build();
    }

    private Conditions buildConditions(MerlinxSearchCriteria criteria) {
        return Conditions.builder()
                .search(buildSearchConditions(criteria))
                .filter(buildFilterConditions(criteria))
                .build();
    }

    private SearchConditions buildSearchConditions(MerlinxSearchCriteria criteria) {
        return SearchConditions.builder()
                .base(buildSearchBase(criteria))
                .build();
    }

    private SearchBase buildSearchBase(MerlinxSearchCriteria criteria) {
        return SearchBase.builder()
                .participantsList(buildParticipants(criteria))
                .availability(List.of("available", "onrequest"))
                .startDate(buildStartDate(criteria))
                .currency(criteria.currency())
                .componentsCombinations(buildComponentsCombinations())
                .operator(criteria.operators())
                .departureLocation(buildLocationCondition(criteria.departureLocationId()))
                .destinationLocation(buildLocationCondition(criteria.destinationLocationId()))
                .nightsBeforeReturn(buildNightsRange(criteria))
                .build();
    }

    private NightsRange buildNightsRange(MerlinxSearchCriteria criteria) {
        return NightsRange.builder()
                .min(criteria.nightsMin())
                .max(criteria.nightsMax())
                .build();
    }

    private LocationCondition buildLocationCondition(String locationId) {
        return LocationCondition.builder()
                .ids(List.of(locationId))
                .build();
    }

    private List<Participant> buildParticipants(MerlinxSearchCriteria criteria) {
        List<Participant> participants = new ArrayList<>();

        addParticipants(participants, "ADULT", criteria.adults());
        addParticipants(participants, "CHILD", criteria.children());

        return participants;
    }

    private void addParticipants(List<Participant> participants, String code, Integer count) {
        if (count == null) {
            return;
        }
        for (int i = 0; i < count; i++) {
            participants.add(buildParticipant(code));
        }
    }

    private Participant buildParticipant(String code) {
        return Participant.builder()
                .code(code)
                .roomIndex(0)
                .build();
    }

    private StartDateRange buildStartDate(MerlinxSearchCriteria criteria) {
        return StartDateRange.builder()
                .min(criteria.departureFrom().toString())
                .max(criteria.departureTo().toString())
                .build();
    }

    private List<List<String>> buildComponentsCombinations() {
        return List.of(List.of("transport.flight", "accommodation.*"));
    }

    private FilterConditions buildFilterConditions(MerlinxSearchCriteria criteria) {
        return FilterConditions.builder()
                .content(buildContentFilter())
                .base(buildFilterBase(criteria))
                .build();
    }

    private ContentFilter buildContentFilter() {
        return ContentFilter.builder()
                .photosRequired(true)
                .build();
    }

    private FilterBase buildFilterBase(MerlinxSearchCriteria criteria) {
        return FilterBase.builder()
                .price(buildFilterPrice(criteria))
                .build();
    }

    private FilterPrice buildFilterPrice(MerlinxSearchCriteria criteria) {
        return FilterPrice.builder()
                .firstPerson(buildFilterPriceRange(criteria))
                .build();
    }

    private FilterPriceRange buildFilterPriceRange(MerlinxSearchCriteria criteria) {
        return FilterPriceRange.builder()
                .min(buildPrice(criteria.minPrice(), criteria.currency()))
                .max(buildPrice(criteria.maxPrice(), criteria.currency()))
                .build();
    }

    private MerlinxPrice buildPrice(BigDecimal amount, String currency) {
        if (amount == null) {
            return null;
        }

        return MerlinxPrice.builder()
                .amount(amount.toPlainString())
                .currency(currency)
                .build();
    }

    private Views buildViews(String previousPageBookmark) {
        return Views.builder()
                .offerList(buildOfferList(previousPageBookmark))
                .build();
    }

    private OfferListView buildOfferList(String previousPageBookmark) {
        return OfferListView.builder()
                .previousPageBookmark(previousPageBookmark)
                .orderBy(MerlinxSearchFields.ORDER_BY_TOTAL_PRICE)
                .fieldList(MerlinxSearchFields.OFFER_FIELDS)
                .build();
    }
}