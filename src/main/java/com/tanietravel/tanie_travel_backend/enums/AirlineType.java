package com.tanietravel.tanie_travel_backend.enums;

import ch.qos.logback.core.util.StringUtil;

public enum AirlineType {
    GDS,
    LOWCOST,
    UNSPECIFIED;

    public static AirlineType fromValue(String value) {
        try {
            return StringUtil.isNullOrEmpty(value) ? null : AirlineType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNSPECIFIED;
        }
    }
}
