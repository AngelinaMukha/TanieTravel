package com.tanietravel.tanie_travel_backend.integration.merlinx.search.dto.response.common;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class IntIdNameResponse {

    @JsonProperty("Id")
    private Integer id;

    @JsonProperty("Name")
    private String name;

}