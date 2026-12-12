package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;

import java.util.List;

@Getter
@Builder
public class UnfilteredFieldValuesView {
    private List<String> fieldList;
}