package io.kite.ecommerce.order.domain.model;

import io.kite.ecommerce.shared.domain.vo.ProductId;
import io.kite.ecommerce.shared.domain.vo.Money;
import io.kite.ecommerce.shared.domain.vo.Price;
import io.kite.ecommerce.shared.domain.vo.Quantity;

public class OrderItem {

    private final ProductId productId;
    private final String productName;
    private final Price unitPriceSnapshot;
    private final Quantity quantity;

    public OrderItem(ProductId productId, String productName,
            Price unitPriceSnapshot, Quantity quantity) {

        if (productId == null) {
            throw new IllegalArgumentException("Product Id must not be null");
        }
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name must not be blank");
        }
        if (unitPriceSnapshot == null) {
            throw new IllegalArgumentException("Unit price must not be null");
        }
        if (quantity == null) {
            throw new IllegalArgumentException("Quantity must not be null");
        }

        this.productId = productId;
        this.productName = productName;
        this.unitPriceSnapshot = unitPriceSnapshot;
        this.quantity = quantity;
    }

    // Getter
    public ProductId productId() {
        return productId;
    }

    public Quantity quantity() {
        return quantity;
    }

    public String productName() {
        return productName;
    }

    public Price unitPriceSnapshot() {
        return unitPriceSnapshot;
    }

    public Money lineTotal() {
        return unitPriceSnapshot.multiply(quantity);
    }

}
