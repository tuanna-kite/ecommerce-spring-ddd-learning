package io.kite.ecommerce.cart.domain.model.vo;

import io.kite.ecommerce.shared.domain.Money;

import java.math.BigDecimal;
import java.util.Currency;

public record Price(Money value) {

    public Price {
        if (value == null) throw new IllegalArgumentException("Price value can not be null");
        if (value.isNegative()) throw new IllegalArgumentException("Price cannot be negative");
    }

    public static Price of(Money value) {
        return new Price(value);
    }

    public static Price of(BigDecimal amount, Currency currency) {
        return new Price(Money.of(amount, currency));
    }

    public Money multiply(Quantity quantity) {
        if (quantity == null) {
            throw new IllegalArgumentException("Quantity must not be null");
        }
        return value.multiply(quantity.value());
    }

}
