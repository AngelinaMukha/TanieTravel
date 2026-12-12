package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.DepartureCity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DepartureCityRepository extends JpaRepository<DepartureCity, Long> {
    Optional<DepartureCity> findByExternalId(String externalId);

    List<DepartureCity> findAllByOrderByNameAsc();

}
