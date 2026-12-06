package com.tanietravel.tanie_travel_backend.integration.merlinx.sync;

import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightPartResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.transport.FlightResponse;
import com.tanietravel.tanie_travel_backend.util.HashUtils;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class TravelPathKeyGenerator {
//    as MerlinX doesn't provide key for full flight, to avoid duplicates
//    example from what merlinX values key is generated:

    //    OUT|1|WAW|2026-11-23|08:50:00|VCE|2026-11-23|10:50:00
//            |
//    RET|1|VCE|2026-11-25|06:15:00|WAW|2026-11-25|08:15:00
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public String generate(FlightResponse flight) {
        String canonicalValue = buildCanonicalValue(flight);

        return HashUtils.sha256(canonicalValue);
    }

    private String buildCanonicalValue(FlightResponse flight) {
        String outbound = buildSegments("OUT", flight.getOut());
        String returned = buildSegments("RET", flight.getRet());

        return outbound + "|" + returned;
    }

    private String buildSegments(String direction, List<FlightPartResponse> segments) {
        if (segments == null || segments.isEmpty()) {
            return direction + ":NONE";
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < segments.size(); i++) {
            if (i > 0) {
                result.append(";");
            }

            result.append(buildSegment(direction, i + 1, segments.get(i)));
        }

        return result.toString();
    }

    private String buildSegment(String direction, int order, FlightPartResponse segment) {
        var departure = segment.getDeparture();
        var destination = segment.getDestination();

        return String.join(
                "|",
                direction,
                String.valueOf(order),

                departure.getCode(),
                departure.getDate().toString(),
                departure.getTime().format(TIME_FORMAT),

                destination.getCode(),
                destination.getDate().toString(),
                destination.getTime().format(TIME_FORMAT)
        );
    }
}