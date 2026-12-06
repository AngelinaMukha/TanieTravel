package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.TourOperator;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TourOperatorRepository extends JpaRepository<TourOperator, Long> {
    Optional<TourOperator> findByExternalId(String externalId);

}