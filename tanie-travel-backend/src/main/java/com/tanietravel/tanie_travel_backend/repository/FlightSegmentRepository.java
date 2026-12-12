package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.FlightSegment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightSegmentRepository extends JpaRepository<FlightSegment, Long> {
    List<FlightSegment> findByTravelPathIdOrderByDirectionAscSegmentOrderAsc(Long travelPathId);
}
