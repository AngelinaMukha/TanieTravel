package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.HotelResponse;
import com.tanietravel.tanie_travel_backend.entity.Hotel;
import com.tanietravel.tanie_travel_backend.repository.HotelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Transactional(readOnly = true)
    public List<HotelResponse> getAllHotels() {
        return hotelRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private HotelResponse toResponse(Hotel hotel) {
        return new HotelResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getStars(),
                hotel.getRating(),
                hotel.getDestination().getName(),
                hotel.getDestination().getCountry().getName()
        );
    }
}