package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.RequestOffer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RequestOfferRepository extends JpaRepository<RequestOffer, Long> {

    List<RequestOffer> findByTravelRequestIdOrderByCreatedAtDesc(Long travelRequestId);

    Optional<RequestOffer> findByTravelRequestIdAndTravelOfferId(Long travelRequestId, Long travelOfferId);
}