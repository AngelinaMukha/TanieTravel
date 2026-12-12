package com.tanietravel.tanie_travel_backend.enums;

public enum CurrencyCode {
    PLN,
    EUR,
    USD;

    public static CurrencyCode fromValue(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        try {
            return CurrencyCode.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
