package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.TravelRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TravelRequestRepository extends JpaRepository<TravelRequest, Long> {

    List<TravelRequest> findByCustomerIdOrderByCreatedAtDesc(Long customerId);

    List<TravelRequest> findAllByOrderByCreatedAtDesc();
}