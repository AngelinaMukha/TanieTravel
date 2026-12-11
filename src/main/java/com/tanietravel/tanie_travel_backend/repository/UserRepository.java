package com.tanietravel.tanie_travel_backend.repository;

import com.tanietravel.tanie_travel_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByActiveTrueOrderByIdAsc();

}