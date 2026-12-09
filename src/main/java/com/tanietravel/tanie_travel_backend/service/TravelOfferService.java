package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.*;
import com.tanietravel.tanie_travel_backend.entity.FlightSegment;
import com.tanietravel.tanie_travel_backend.entity.OfferPriceProfile;
import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import com.tanietravel.tanie_travel_backend.enums.HotOfferPriceStatus;
import com.tanietravel.tanie_travel_backend.enums.OfferSort;
import com.tanietravel.tanie_travel_backend.exception.ResourceNotFoundException;
import com.tanietravel.tanie_travel_backend.repository.FlightSegmentRepository;
import com.tanietravel.tanie_travel_backend.repository.TravelOfferRepository;
import com.tanietravel.tanie_travel_backend.specification.TravelOfferSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TravelOfferService {
    private final TravelOfferRepository travelOfferRepository;
    private final FlightSegmentRepository flightSegmentRepository;

    private static final int HOT_OFFERS_LIMIT = 60;
    private static final long MIN_HISTORY_RECORDS = 3L;

    private static final BigDecimal HOT_PRICE_MULTIPLIER = new BigDecimal("1.05");

    private static final BigDecimal SUPER_PRICE_PERCENT = new BigDecimal("3");
    private static final BigDecimal HOT_PRICE_PERCENT = new BigDecimal("5");


    public TravelOfferService(TravelOfferRepository travelOfferRepository, FlightSegmentRepository flightSegmentRepository) {
        this.travelOfferRepository = travelOfferRepository;
        this.flightSegmentRepository = flightSegmentRepository;
    }

    @Transactional(readOnly = true)
    public Page<TravelOfferResponse> getAllActiveOffers(OfferSearchCriteria criteria, OfferSort sortOption, int page, int size) {
        Specification<TravelOffer> specification = TravelOfferSpecification.withCriteria(criteria);

        Sort sort = switch (sortOption) {
            case NEWEST -> Sort.by(Sort.Direction.DESC, "createdAt");

            case LOWEST_PRICE -> Sort.by(Sort.Direction.ASC, "price");

            case NEAREST_DEPARTURE -> Sort.by(Sort.Direction.ASC, "departureDate");

            case BEST_RATING -> Sort.by(Sort.Direction.DESC, "hotel.rating");
        };
        Pageable pageable = PageRequest.of(page, size, sort);

        return travelOfferRepository
                .findAll(specification, pageable)
                .map(this::toOfferResponse);
    }

    @Transactional(readOnly = true)
    public List<HotOfferResponse> getHotOffers() {
        List<TravelOffer> offers = travelOfferRepository.findHotOffers(
                LocalDate.now(),
                MIN_HISTORY_RECORDS,
                HOT_PRICE_MULTIPLIER,
                PageRequest.of(0, HOT_OFFERS_LIMIT)
        );

        List<HotOfferResponse> response = new ArrayList<>();

        for (TravelOffer offer : offers) {
            OfferPriceProfile profile = offer.getOfferPriceProfile();

            BigDecimal minimumPrice = profile.getMinPriceAllTime();
            BigDecimal differencePercent = calculateDifferencePercent(offer.getPrice(), minimumPrice);
            HotOfferPriceStatus priceStatus = resolvePriceStatus(differencePercent);

            response.add(new HotOfferResponse(toOfferResponse(offer), minimumPrice, differencePercent, priceStatus));
        }

        return response;
    }

    @Transactional(readOnly = true)
    public TravelOfferDetailsResponse getTravelOfferById(Long id) {
        TravelOffer travelOffer = travelOfferRepository.findByIdAndActiveTrue(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Travel offer is not found, with id: " + id));
        List<FlightSegmentResponse> flightSegments;
        if (travelOffer.getTravelPath() == null) {
            flightSegments = List.of();
        } else {
            flightSegments = flightSegmentRepository
                    .findByTravelPathIdOrderByDirectionAscSegmentOrderAsc(travelOffer.getTravelPath().getId())
                    .stream()
                    .map(this::toFlightSegmentResponse)
                    .toList();
        }

        return new TravelOfferDetailsResponse(
                toOfferResponse(travelOffer),
                flightSegments
        );
    }

    private TravelOfferResponse toOfferResponse(TravelOffer offer) {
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
                offer.getRoomType(),
                offer.getHotel().getThumbnailUrl()
        );
    }

    private FlightSegmentResponse toFlightSegmentResponse(FlightSegment flightSegment) {
        return new FlightSegmentResponse(
                flightSegment.getId(),
                flightSegment.getDirection(),
                flightSegment.getSegmentOrder(),
                flightSegment.getDepartureAirportCode(),
                flightSegment.getArrivalAirportCode(),
                flightSegment.getDepartureAt(),
                flightSegment.getArrivalAt(),
                flightSegment.getAirlineCode(),
                flightSegment.getFlightNumber()
        );
    }

    private BigDecimal calculateDifferencePercent(BigDecimal currentPrice, BigDecimal minimumPrice) {
        return currentPrice
                .subtract(minimumPrice)
                .multiply(BigDecimal.valueOf(100))
                .divide(minimumPrice, 2, RoundingMode.HALF_UP);
    }

    private HotOfferPriceStatus resolvePriceStatus(BigDecimal differencePercent) {
        if (differencePercent.compareTo(BigDecimal.ZERO) <= 0) {
            return HotOfferPriceStatus.LOWEST_PRICE;
        }

        if (differencePercent.compareTo(SUPER_PRICE_PERCENT) <= 0) {
            return HotOfferPriceStatus.SUPER_PRICE;
        }

        if (differencePercent.compareTo(HOT_PRICE_PERCENT) <= 0) {
            return HotOfferPriceStatus.GOOD_PRICE;
        }

        return HotOfferPriceStatus.NORMAL_PRICE;
    }
}