package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.PriceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PriceRecordRepository extends JpaRepository<PriceRecord, Long> {

    List<PriceRecord> findByTravelOfferIdOrderByRecordedAtAsc(Long travelOfferId);
}