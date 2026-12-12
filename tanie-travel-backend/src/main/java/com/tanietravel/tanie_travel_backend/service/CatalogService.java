package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.CatalogOptionResponse;
import com.tanietravel.tanie_travel_backend.entity.DepartureCity;
import com.tanietravel.tanie_travel_backend.entity.Destination;
import com.tanietravel.tanie_travel_backend.mapper.CatalogOptionMapper;
import com.tanietravel.tanie_travel_backend.repository.DepartureCityRepository;
import com.tanietravel.tanie_travel_backend.repository.DestinationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CatalogService {

    private final DepartureCityRepository departureCityRepository;
    private final DestinationRepository destinationRepository;
    private final CatalogOptionMapper catalogOptionMapper;

    @Transactional(readOnly = true)
    public List<CatalogOptionResponse> getDepartureCities() {

        List<DepartureCity> departureCities = departureCityRepository.findAllByOrderByNameAsc();
        List<CatalogOptionResponse> result = new ArrayList<>();

        for (DepartureCity departureCity : departureCities) {
            result.add(catalogOptionMapper.toResponse(departureCity));
        }

        return result;
    }

    @Transactional(readOnly = true)
    public List<CatalogOptionResponse> getDestinations() {
        List<Destination> destinations = destinationRepository.findAllByOrderByNameAsc();
        List<CatalogOptionResponse> result = new ArrayList<>();

        for (Destination destination : destinations) {
            result.add(catalogOptionMapper.toResponse(destination));
        }

        return result;

    }
}