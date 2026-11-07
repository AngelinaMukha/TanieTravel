package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

import java.util.Map;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OfferListResponse {

    private Map<String, OfferListItem> items;

    private Boolean more;

    private String pageBookmark;

}