package com.tanietravel.tanie_travel_backend.util;

import ch.qos.logback.core.util.StringUtil;

import java.math.BigDecimal;

public final class ConversionUtils {

    private ConversionUtils() {
    }

    public static Integer toIntegerOrNull(String value) {
        try {
            return StringUtil.isNullOrEmpty(value) ? null : Integer.valueOf(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static BigDecimal toBigDecimalOrNull(String value) {
        try {
            return StringUtil.isNullOrEmpty(value) ? null : new BigDecimal(value);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}