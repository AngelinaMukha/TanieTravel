package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.request;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class OfferListView {

    private List<String> orderBy;

    private List<String> fieldList;

    private String previousPageBookmark;

    //remove in future
    private Integer limit;

}