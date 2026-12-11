package com.tanietravel.tanie_travel_backend.dto;

public record UserResponse(Long id,
                           String email,
                           String firstName,
                           String lastName,
                           String role
) {
}