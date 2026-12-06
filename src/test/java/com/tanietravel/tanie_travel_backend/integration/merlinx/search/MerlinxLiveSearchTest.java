package com.tanietravel.tanie_travel_backend.integration.merlinx.search;

import com.tanietravel.tanie_travel_backend.integration.merlinx.MerlinxAuthClient;
import com.tanietravel.tanie_travel_backend.integration.merlinx.MerlinxTravelClient;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request.MerlinxTravelSearchRequest;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxTravelSearchResponse;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchCriteria;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.factory.MerlinxSearchRequestFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("live")
@EnabledIfEnvironmentVariable(named = "RUN_MERLINX_LIVE_TEST",
        matches = "true")
class MerlinxLiveSearchTest {
    @Autowired
    private MerlinxAuthClient authClient;

    @Autowired
    private MerlinxTravelClient travelClient;

    @Autowired
    private MerlinxSearchRequestFactory requestFactory;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldPerformRealMerlinxSearch() throws Exception {
        MerlinxSearchCriteria criteria = buildCriteria();
        MerlinxTravelSearchRequest request =
                requestFactory.create(criteria);

        printJson("REAL MERLINX REQUEST", request);
        String token = authClient.getToken().token();

        assertNotNull(token);

        MerlinxTravelSearchResponse response =
                travelClient.search(token, request);

        assertNotNull(response);

        printJson("REAL MERLINX RESPONSE", response);
    }

    private MerlinxSearchCriteria buildCriteria() {
        return new MerlinxSearchCriteria(
                LocalDate.of(2026, 11, 10),
                LocalDate.of(2026, 12, 31),
                2,
                0,
                BigDecimal.ZERO,
                new BigDecimal("100000"),
                "PLN",
                null,
                "0x576172737a617761", // Warsaw
                "11_64", // Hurghada
                7,
                14
        );
    }

    private void printJson(String title, Object value) throws Exception {
        String json = objectMapper
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(value);

        System.out.println();
        System.out.println("========== " + title + " ==========");
        System.out.println(json);
        System.out.println("==========================================");
    }
}