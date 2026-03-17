package io.kite.ecommerce.tests;

import io.kite.ecommerce.shared.domain.Money;

public class TestImpl {

    public static void main(String[] args) {
        Money price = Money.of("1000", "USD");
        System.out.println(price);
    }
}
