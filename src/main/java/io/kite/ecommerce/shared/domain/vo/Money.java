package io.kite.ecommerce.shared.domain.vo;

import org.jspecify.annotations.NonNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

public final class Money implements Comparable<Money> {

    private final BigDecimal amount;
    private final Currency currency;

    private Money(BigDecimal amount, Currency currency) {
        if (amount == null) throw new IllegalArgumentException("Amount must not be null");
        if (currency == null) throw new IllegalArgumentException("Currency must not be null");

        int scale = currency.getDefaultFractionDigits();
        if (scale < 0) {
            throw new IllegalArgumentException("Unsupported currency fraction digits");
        }
        this.amount = amount.setScale(scale, RoundingMode.HALF_UP);
        this.currency = currency;
    }

    public static Money of(BigDecimal amount, Currency currency) {
        return new Money(amount, currency);
    }


    // State
    public BigDecimal amount() {
        return amount;
    }

    public Currency currency() {
        return currency;
    }

    public static Money zero(Currency currency) {
        if (currency == null) {
            throw new IllegalArgumentException("Currency can not be null");
        }
        return new Money(BigDecimal.ZERO, currency);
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
        return multiply(BigDecimal.valueOf(multiplier));
    }

    public Money multiply(BigDecimal multiplier) {
        if (multiplier == null) {
            throw new IllegalArgumentException("Multiplier can not be null");
        }
        if (multiplier.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Multiplier must be greater than zero");
        }

        return Money.of(amount.multiply(multiplier), currency);
    }

    // Comparisons
    public boolean isNegative() {
        return amount.signum() < 0;
    }

    public boolean isNegativeOrZero() {
        return amount.signum() <= 0;
    }

    public boolean isZero() {
        return amount.signum() == 0;
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean greaterThan(Money other) {
        ensureSameCurrency(other);
        return amount.compareTo(other.amount) > 0;
    }

    public boolean greaterThanOrEqualTo(Money other) {
        ensureSameCurrency(other);
        return amount.compareTo(other.amount) >= 0;
    }

    // TODO: lessThan(other)

    // TODO: lessThanOrEqual(other)

    // Validate
    private void ensureSameCurrency(Money other) {
        if (other == null) {
            throw new IllegalArgumentException("Money must not be null");
        }
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }

    @Override
    public int compareTo(@NonNull Money other) {
        ensureSameCurrency(other);
        return amount.compareTo(other.amount);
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

}
