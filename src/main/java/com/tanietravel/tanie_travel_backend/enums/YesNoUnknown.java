package com.tanietravel.tanie_travel_backend.enums;

import ch.qos.logback.core.util.StringUtil;

public enum YesNoUnknown {
    YES,
    NO,
    UNSPECIFIED;

    public static YesNoUnknown fromValue(String value) {
        try {
            return StringUtil.isNullOrEmpty(value) ? null : YesNoUnknown.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return UNSPECIFIED;
        }
    }
}
