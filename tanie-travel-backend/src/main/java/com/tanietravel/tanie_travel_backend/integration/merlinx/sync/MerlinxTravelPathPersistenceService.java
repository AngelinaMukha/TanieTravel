package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.entity.FlightSegment;
import com.tanietravel.tanie_travel_backend.entity.TravelPath;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.TransportResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper.MerlinxTravelPathMapper;
import com.tanietravel.tanie_travel_backend.repository.FlightSegmentRepository;
import com.tanietravel.tanie_travel_backend.repository.TravelPathRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

//    TravelPath
//    FlightSegment
//    TravelPathKeyGenerator
@Service
@RequiredArgsConstructor
public class MerlinxTravelPathPersistenceService {

    private final TravelPathRepository travelPathRepository;
    private final FlightSegmentRepository flightSegmentRepository;

    private final MerlinxTravelPathMapper travelPathMapper;
    private final TravelPathKeyGenerator keyGenerator;

    private final MerlinxFlightSegmentFactory flightSegmentFactory;

    public TravelPath resolve(TransportResponse transport) {
        if (transport == null || transport.getFlight() == null) {
            return null;
        }

        FlightResponse flight = transport.getFlight();

        String pathKey = keyGenerator.generate(flight);

        return travelPathRepository
                .findByExternalId(pathKey)
                .map(path -> update(path, flight))
                .orElseGet(() -> create(pathKey, flight));
    }

    private TravelPath update(TravelPath travelPath, FlightResponse flight) {
        travelPathMapper.update(flight, travelPath);
        return travelPathRepository.save(travelPath);
    }

    private TravelPath create(String pathKey, FlightResponse flight) {
        TravelPath travelPath = new TravelPath();
        travelPath.setExternalId(pathKey);

        travelPathMapper.update(flight, travelPath);

        TravelPath saved = travelPathRepository.save(travelPath);
        List<FlightSegment> segments = flightSegmentFactory.create(flight, saved);

        flightSegmentRepository.saveAll(segments);

        return saved;
    }

}
