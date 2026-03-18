package io.kite.ecommerce.cart.domain.model;

import io.kite.ecommerce.shared.domain.vo.Price;
import io.kite.ecommerce.shared.domain.vo.ProductId;
import io.kite.ecommerce.shared.domain.vo.Quantity;
import io.kite.ecommerce.shared.domain.vo.Money;

public class CartItem {

    private final ProductId productId;
    private final String productName;
    private final Price unitPrice;
    private Quantity quantity;

    public CartItem(ProductId productId, String productName, Price unitPrice, Quantity quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("Product Id must not be null");
        }
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank");
        }
        if (unitPrice == null) {
            throw new IllegalArgumentException("Unit price must not be null");
        }
        if (quantity == null) {
            throw new IllegalArgumentException("Quantity must not be null");
        }

        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // Getter
    public ProductId productId() {
        return productId;
    }

    public Quantity quantity() {
        return quantity;
    }

    public Price unitPrice() {
        return unitPrice;
    }

    public Money lineTotal() {
        return unitPrice.multiply(quantity);
    }

    // Operations
    public void increaseQuantity(Quantity amount) {
        this.quantity = quantity.increase(amount);
    }

    public void changeQuantity(Quantity newQuantity) {
        this.quantity = newQuantity;
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", unitPrice=" + unitPrice +
                ", quantity=" + quantity +
                '}';
    }
}
