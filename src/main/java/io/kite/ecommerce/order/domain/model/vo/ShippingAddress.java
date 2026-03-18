package io.kite.ecommerce.order.domain.model.vo;

public record ShippingAddress(
        String line1, String ward, String district, String city, String countryCode) {

    public ShippingAddress {
        line1 = normalizeRequired(line1, "line1");
        ward = normalizeOptional(ward);
        district = normalizeOptional(district);
        city = normalizeRequired(city, "city");
        countryCode = normalizeRequired(countryCode, "countryCode").toUpperCase();
    }

    private static String normalizeRequired(String value, String field) {
        if (value == null) {
            throw new IllegalArgumentException(field + " must not be null");
        }
        value = value.trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value;
    }

    private static String normalizeOptional(String value) {
        if (value == null) {
            return null;
        }
        value = value.trim();
        return value.isEmpty() ? null : value;
    }
}
