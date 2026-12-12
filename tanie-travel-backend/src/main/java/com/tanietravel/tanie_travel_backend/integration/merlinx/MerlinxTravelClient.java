package com.tanietravel.tanie_travel_backend.integration.merlinx;

import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request.MerlinxTravelSearchRequest;
import com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.MerlinxTravelSearchResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MerlinxTravelClient {
    private final RestClient restClient;

    public MerlinxTravelClient(MerlinxProperties properties) {
        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .build();
    }

    public MerlinxTravelSearchResponse search(String token, MerlinxTravelSearchRequest request) {
        return restClient.post()
                .uri("/v5/data/travel/search")
                .header("X-TOKEN", token)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(MerlinxTravelSearchResponse.class);
    }
}