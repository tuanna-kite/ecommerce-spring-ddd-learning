package io.kite.ecommerce.order.domain.model.vo;


import java.util.UUID;

public record OrderId(String value) {

    public OrderId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("CartId must not be blank");
        }
    }

    public static OrderId newId() {
        return new OrderId(UUID.randomUUID().toString());
    }

    @Override
    public String toString() {
        return value;
    }

}
