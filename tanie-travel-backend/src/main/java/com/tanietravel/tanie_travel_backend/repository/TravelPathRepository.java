package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.TravelPath;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TravelPathRepository extends JpaRepository<TravelPath, Long> {
    Optional<TravelPath> findByExternalId(String externalId);

}
