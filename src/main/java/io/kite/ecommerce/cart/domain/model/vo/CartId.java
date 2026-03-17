package io.kite.ecommerce.cart.domain.model.vo;

import java.util.UUID;

public record CartId(String value) {

    public CartId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CartId must not be blank");
        }
    }

    public static CartId newId() {
        return new CartId(UUID.randomUUID().toString());
    }

    @Override
    public String toString() {
        return value;
    }
}
