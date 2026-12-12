package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceRecordRepository extends JpaRepository<PriceRecord, Long> {

    List<PriceRecord> findByOfferPriceProfileIdOrderByDepartureDateAsc(Long offerPriceProfileId);

    Optional<PriceRecord> findByOfferPriceProfileIdAndDepartureDate(Long offerPriceProfileId,
                                                                    LocalDate departureDate);
}