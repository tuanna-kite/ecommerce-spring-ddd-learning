package io.kite.ecommerce.shared.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public class Money {

    private final BigDecimal amount;
    private final Currency currency;

    private Money(BigDecimal amount, Currency currency) {
        if (amount == null) throw new IllegalArgumentException("Amount must not be null");
        if (currency == null) throw new IllegalArgumentException("Currency must not be null");

        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
        this.currency = currency;
    }

    public static Money of(BigDecimal amount, Currency currency) {
        return new Money(amount, currency);
    }

    public static Money of(String amount, String currency) {
        return new Money(new BigDecimal(amount), Currency.getInstance(currency));
    }

    // State
    public BigDecimal amount() {
        return amount;
    }

    public Currency currency() {
        return currency;
    }

    public static Money zero(String currency) {
        return new Money(BigDecimal.ZERO, Currency.getInstance(currency));
    }

    public boolean isNegative() {
        return amount.signum() < 0;
    }

    public boolean isNegativeOrZero() {
        return amount.signum() <= 0;
    }

    // Operation
    public Money add(Money other) {
        ensureSameCurrency(other);
        BigDecimal total = amount.add(other.amount);
        return Money.of(total, currency);
    }

    public Money subtract(Money other) {
        ensureSameCurrency(other);
        BigDecimal total = amount.subtract(other.amount);
        return Money.of(total, currency);
    }

    public Money multiply(int multiplier) {
        if (multiplier <= 0) {
            throw new IllegalArgumentException(
                    "Multiplier must be greater than zero");
        }

        BigDecimal result = amount.multiply(BigDecimal.valueOf(multiplier));
        return Money.of(result, currency);
    }

    // Validate
    private void ensureSameCurrency(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Money money = (Money) o;
        return amount.equals(money.amount) && currency.equals(money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, currency);
    }

    @Override
    public String toString() {
        return amount + " " + currency.getCurrencyCode();
    }
}
