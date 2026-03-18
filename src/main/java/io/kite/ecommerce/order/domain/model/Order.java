package io.kite.ecommerce.order.domain.model;

import io.kite.ecommerce.order.domain.model.vo.*;
import io.kite.ecommerce.shared.domain.vo.*;

import java.util.ArrayList;
import java.util.Currency;
import java.util.List;

public class Order {

    private final OrderId id;
    private final CustomerId customerId;
    private final ShippingAddress shippingAddress;
    private final Currency currency;
    private final List<OrderItem> items;
    private OrderStatus status;
    private Money totalAmount;

    private Order(OrderId id, CustomerId customerId, ShippingAddress shippingAddress, Currency currency) {
        if (id == null) {
            throw new IllegalArgumentException("OrderId must not be null");
        }
        if (customerId == null) {
            throw new IllegalArgumentException("CustomerId must not be null");
        }
        if (shippingAddress == null) {
            throw new IllegalArgumentException("Shipping address must not be null");
        }
        if (currency == null) {
            throw new IllegalArgumentException("Currency must not be null");
        }

        this.currency = currency;
        this.shippingAddress = shippingAddress;
        this.customerId = customerId;
        this.id = id;
        this.items = new ArrayList<>();
        this.status = OrderStatus.DRAFT;
        this.totalAmount = Money.zero(currency);
    }

    public static Order createDraft(
            OrderId id, CustomerId customerId, ShippingAddress shippingAddress, Currency currency) {
        return new Order(id, customerId, shippingAddress, currency);
    }

    // Getter
    public OrderId id() {
        return id;
    }

    public CustomerId customerId() {
        return customerId;
    }

    public ShippingAddress shippingAddress() {
        return shippingAddress;
    }

    public OrderStatus status() {
        return status;
    }

    public Money totalAmount() {
        return totalAmount;
    }

    public List<OrderItem> items() {
        return List.copyOf(items);
    }

    // Operations
    public void addItem(ProductId productId, String productName, Price unitPrice, Quantity quantity) {
        if (status != OrderStatus.DRAFT) {
            throw new IllegalStateException("Order cannot be modified in current status");
        }
        ensureSameCurrency(unitPrice);
        OrderItem newItem = new OrderItem(productId, productName, unitPrice, quantity);
        items.add(newItem);
        recalculateTotal();
    }

    public void place() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Order must contain at least one item");
        }
        recalculateTotal();
        if (totalAmount.isNegativeOrZero()) {
            throw new IllegalStateException("Order total must be greater than zero");
        }
        status = OrderStatus.PENDING_PAYMENT;
    }

    public void markAsPaid() {
        if (status != OrderStatus.PENDING_PAYMENT) {
            throw new IllegalStateException("Only pending payment order can be marked as paid");
        }
        this.status = OrderStatus.PAID;
    }

    public void ship() {
        if (status != OrderStatus.PAID) {
            throw new IllegalStateException("Only paid order can be shipped");
        }
        this.status = OrderStatus.SHIPPED;
    }

    public void complete() {
        if (status != OrderStatus.SHIPPED) {
            throw new IllegalStateException("Only shipped order can be completed");
        }
        this.status = OrderStatus.COMPLETED;
    }

    public void cancel() {
        if (status == OrderStatus.SHIPPED || status == OrderStatus.COMPLETED) {
            throw new IllegalStateException("Shipped or completed order cannot be cancelled");
        }
        if (status == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Order already cancelled");
        }
        this.status = OrderStatus.CANCELLED;
    }

    private void recalculateTotal() {
        totalAmount = items.stream()
                .map(OrderItem::lineTotal)
                .reduce(Money.zero(currency), Money::add);
    }

    // Validate
    private void ensureSameCurrency(Price unitPrice) {
        if (!unitPrice.value().currency().equals(currency)) {
            throw new IllegalArgumentException("Item currency must match order currency");
        }
    }
}
