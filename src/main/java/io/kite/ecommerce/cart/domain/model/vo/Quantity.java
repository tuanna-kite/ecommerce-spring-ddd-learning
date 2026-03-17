package io.kite.ecommerce.cart.domain.model.vo;

public record Quantity(int value) {

    public Quantity {
        if (value <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }

    public Quantity increase(Quantity other) {
        if (other == null) throw new IllegalArgumentException("Other quantity must not be null");
        return new Quantity(this.value + other.value());
    }

    public Quantity decrease(Quantity other) {
        if (other == null) {
            throw new IllegalArgumentException("Other quantity must not be null");
        }

        if(value - other.value <= 0) {
            throw new IllegalArgumentException("Other quantity must smaller than current quantity");
        }

        return new Quantity(this.value - other.value);
    }

}
