package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class RegionListView {
    private List<String> fieldList;
}