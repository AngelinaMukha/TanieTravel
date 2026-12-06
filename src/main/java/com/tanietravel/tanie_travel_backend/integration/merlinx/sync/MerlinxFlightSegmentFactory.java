package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.entity.FlightSegment;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightPartResponse;
import com.tanietravel.tanie_travel_backend.entity.TravelPath;
import com.tanietravel.tanie_travel_backend.enums.FlightDirection;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.mapper.MerlinxFlightMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class MerlinxFlightSegmentFactory {

    private final MerlinxFlightMapper flightMapper;

    public List<FlightSegment> create(FlightResponse flight, TravelPath travelPath) {
        List<FlightSegment> segments = new ArrayList<>();

        addSegments(segments, flight.getOut(), travelPath, FlightDirection.OUTBOUND);
        addSegments(segments, flight.getRet(), travelPath, FlightDirection.RETURN);

        return segments;
    }

    private void addSegments(List<FlightSegment> result, List<FlightPartResponse> parts,
                             TravelPath travelPath, FlightDirection direction) {
        if (parts == null || parts.isEmpty()) {
            return;
        }

        for (int i = 0; i < parts.size(); i++) {
            FlightSegment segment = flightMapper.map(parts.get(i));
            segment.setTravelPath(travelPath);
            segment.setDirection(direction);
            segment.setSegmentOrder(i + 1);

            result.add(segment);
        }
    }
}