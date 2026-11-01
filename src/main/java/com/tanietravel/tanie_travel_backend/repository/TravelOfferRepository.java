package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface TravelOfferRepository extends JpaRepository<TravelOffer, Long>,
        JpaSpecificationExecutor<TravelOffer> {

    Optional<TravelOffer> findByExternalId(String externalId);
    List<TravelOffer> findByActiveTrue(Sort sort);
}