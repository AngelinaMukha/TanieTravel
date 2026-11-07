package com.tanietravel.tanie_travel_backend.integration.merlinx.token.request;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Builder
@Getter
public class MerlinxTokenRequest {
    @NonNull
    private String login;
    @NonNull
    private String expedient;
    private String password;
    private String subsystem;
    @NonNull
    private String domain;
    @NonNull
    private String source;
    @Builder.Default
    private String type = "web";
    @Builder.Default
    private String language = "pl";
}