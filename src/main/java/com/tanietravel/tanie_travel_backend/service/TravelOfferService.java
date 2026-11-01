package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.OfferSearchCriteria;
import com.tanietravel.tanie_travel_backend.dto.TravelOfferResponse;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.enums.OfferSort;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import specification.TravelOfferSpecification;

import java.util.List;

@Service
public class TravelOfferService {
    private final TravelOfferRepository travelOfferRepository;

    public TravelOfferService(TravelOfferRepository travelOfferRepository) {
        this.travelOfferRepository = travelOfferRepository;
    }

    @Transactional(readOnly = true)
    public List<TravelOfferResponse> getAllActiveOffers(OfferSearchCriteria criteria, OfferSort sortOption) {
        Specification<TravelOffer> specification = TravelOfferSpecification.withCriteria(criteria);

        Sort sort = switch (sortOption) {
            case NEWEST -> Sort.by(Sort.Direction.DESC, "createdAt");

            case LOWEST_PRICE -> Sort.by(Sort.Direction.ASC, "price");

            case NEAREST_DEPARTURE -> Sort.by(Sort.Direction.ASC, "departureDate");

            case BEST_RATING -> Sort.by(Sort.Direction.DESC, "hotel.rating");
        };

        return travelOfferRepository
                .findAll(specification, sort)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private TravelOfferResponse toResponse(TravelOffer offer) {
        return new TravelOfferResponse(
                offer.getId(),
                offer.getExternalId(),
                offer.getHotel().getId(),
                offer.getHotel().getName(),
                offer.getHotel().getStars(),
                offer.getHotel().getRating(),
                offer.getHotel().getDestination().getId(),
                offer.getHotel().getDestination().getName(),
                offer.getHotel().getDestination().getCountry().getName(),
                offer.getDepartureCity().getId(),
                offer.getDepartureCity().getName(),
                offer.getTourOperator().getId(),
                offer.getTourOperator().getName(),
                offer.getMealType().getId(),
                offer.getMealType().getName(),
                offer.getDepartureDate(),
                offer.getReturnDate(),
                offer.getNights(),
                offer.getAdults(),
                offer.getChildren(),
                offer.getPrice(),
                offer.getCurrency(),
                offer.getAvailablePlaces(),
                offer.getCreatedAt(),
                offer.getRoomType()
        );
    }
}