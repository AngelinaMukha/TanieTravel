package com.tanietravel.tanie_travel_backend.integration.merlinx;

import com.tanietravel.tanie_travel_backend.integration.merlinx.token.request.MerlinxTokenRequest;
import com.tanietravel.tanie_travel_backend.integration.merlinx.token.response.MerlinxTokenResponse;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MerlinxAuthClient {

    private final RestClient restClient;
    private final MerlinxProperties properties;

    public MerlinxAuthClient(MerlinxProperties properties) {
        this.properties = properties;

        this.restClient = RestClient.builder()
                .baseUrl(properties.getBaseUrl())
                .build();
    }

    public MerlinxTokenResponse getToken() {
        MerlinxTokenRequest request = MerlinxTokenRequest.builder()
                .login(properties.getLogin())
                .expedient("")
                .password(properties.getPassword())
                .domain(properties.getSrcDomain())
                .source(properties.getSource())
                .build();

        return restClient.post()
                .uri("/v5/token/new")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(MerlinxTokenResponse.class);
    }
}