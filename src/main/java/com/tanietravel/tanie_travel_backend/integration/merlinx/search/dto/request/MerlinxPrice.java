package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

@Getter
@Builder
public class MerlinxPrice {
    @NonNull
    private String amount;

    @NonNull
    private String currency;
}