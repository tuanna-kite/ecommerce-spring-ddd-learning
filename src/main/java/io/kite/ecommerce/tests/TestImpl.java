package io.kite.ecommerce.tests;

import io.kite.ecommerce.shared.domain.vo.Money;

import java.math.BigDecimal;
import java.util.Currency;

public class TestImpl {

    public static void main(String[] args) {
        Money price = Money.of(new BigDecimal("1000"), Currency.getInstance("USD"));
        System.out.println(price);
    }
}
