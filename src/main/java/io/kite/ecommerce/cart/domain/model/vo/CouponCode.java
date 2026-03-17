package io.kite.ecommerce.cart.domain.model.vo;

public record CouponCode(String value) {

    public CouponCode {
        if (value == null) {
            throw new IllegalArgumentException("CouponCode value can not be null");
        }
        value = value.trim().toUpperCase();
        if (value.isBlank()) {
            throw new IllegalArgumentException("CouponCode must not be blank");
        }
        if (!value.matches("[A-Z0-9_-]{3,30}")) {
            throw new IllegalArgumentException("Invalid coupon code format");
        }
    }

}
