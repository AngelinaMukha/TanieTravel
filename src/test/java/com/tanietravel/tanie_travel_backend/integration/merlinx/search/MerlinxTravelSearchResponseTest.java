package com.tanietravel.tanie_travel_backend.integration.merlinx.search;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tools.jackson.databind.ObjectMapper;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxTravelSearchResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.OfferListItem;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MerlinxTravelSearchResponseTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldDeserializeMerlinxSearchResponse() throws Exception {
        MerlinxTravelSearchResponse response = readResponse();

        assertNotNull(response);
        assertNotNull(response.getOfferList());
        assertNotNull(response.getOfferList().getItems());
        assertFalse(response.getOfferList().getItems().isEmpty());
    }

    @Test
    void shouldDeserializeOfferData() throws Exception {
        MerlinxTravelSearchResponse response = readResponse();

        OfferListItem item = response.getOfferList()
                .getItems()
                .values()
                .iterator()
                .next();

        assertNotNull(item.getOffer());
        assertNotNull(item.getOffer().getBase());
        assertNotNull(item.getOffer().getAccommodation());
        assertNotNull(item.getOffer().getTransport());
    }

    @Test
    void shouldDeserializeFlightData() throws Exception {
        MerlinxTravelSearchResponse response = readResponse();

        OfferListItem item = response.getOfferList()
                .getItems()
                .values()
                .iterator()
                .next();

        var flight = item.getOffer()
                .getTransport()
                .getFlight();

        assertNotNull(flight);
        assertNotNull(flight.getOut());
        assertNotNull(flight.getRet());

        assertFalse(flight.getOut().isEmpty());
        assertFalse(flight.getRet().isEmpty());

        assertNotNull(flight.getAirlineType());
        assertNotNull(flight.getLuggage());
        assertNotNull(flight.getStops());
    }

    private MerlinxTravelSearchResponse readResponse() throws Exception {
        try (InputStream inputStream = getClass()
                .getResourceAsStream("/merlinx/payload_search_resp.json")) {
            assertNotNull(inputStream);

            return objectMapper.readValue(
                    inputStream,
                    MerlinxTravelSearchResponse.class
            );
        }
    }
}