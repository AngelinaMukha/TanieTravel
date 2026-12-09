package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.TravelOffer;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TravelOfferRepository extends JpaRepository<TravelOffer, Long>,
        JpaSpecificationExecutor<TravelOffer> {

    Optional<TravelOffer> findByExternalId(String externalId);

    Optional<TravelOffer> findByIdAndActiveTrue(Long id);

    Optional<TravelOffer> findByLogicalOfferKey(String logicalOfferKey);

    @Query("""
            SELECT offer
            FROM TravelOffer offer
            JOIN FETCH offer.offerPriceProfile profile
            WHERE offer.active = true
                AND offer.departureDate >= :today 
                AND profile.priceRecordsCount >= :minHistoryRecords
                AND profile.minPriceAllTime > 0
                AND offer.price > 0
                AND offer.price <= profile.minPriceAllTime * :maxPriceMultiplier
            ORDER BY offer.price / profile.minPriceAllTime ASC,
                     offer.price ASC,
                     offer.id ASC
            """)
    List<TravelOffer> findHotOffers(
            @Param("today") LocalDate today,
            @Param("minHistoryRecords") long minHistoryRecords,
            @Param("maxPriceMultiplier") BigDecimal maxPriceMultiplier,
            Pageable pageable
    );
}