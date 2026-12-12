package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
public class Participant {

    @NonNull
    private String code;

    @Builder.Default
    private Integer roomIndex = 0;
}