package com.tanietravel.tanie_travel_backend.enums;

import ch.qos.logback.core.util.StringUtil;

public enum OfferAvailabilityStatus {
    AVAILABLE,
    ONREQUEST,
    NOTAVAILABLE,
    UNKNOWN;

    public static OfferAvailabilityStatus fromValue(String value) {
        try {
            return StringUtil.isNullOrEmpty(value) ? UNKNOWN : OfferAvailabilityStatus.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNKNOWN;
        }
    }
}
