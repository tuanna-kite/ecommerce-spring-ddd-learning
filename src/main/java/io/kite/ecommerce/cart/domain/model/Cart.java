package io.kite.ecommerce.cart.domain.model;

import io.kite.ecommerce.cart.domain.model.vo.*;
import io.kite.ecommerce.shared.domain.Money;

import java.util.*;
import java.util.List;

public class Cart {

    private final CartId id;
    private final CustomerId customerId;
    private final Currency currency;
    private final Map<ProductId, CartItem> items;
    private CouponCode appliedCoupon;
    private CartStatus status;

    public Cart(CustomerId customerId, Currency currency) {
        this(CartId.newId(), customerId, currency, CartStatus.ACTIVE);
    }

    public Cart(CartId id, CustomerId customerId, Currency currency, CartStatus status) {
        if (id == null) {
            throw new IllegalArgumentException("CartId must not be null");
        }
        if (customerId == null) {
            throw new IllegalArgumentException("CustomerId must not be null");
        }
        if (currency == null) {
            throw new IllegalArgumentException("Currency must not be null");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status must not be null");
        }

        this.id = id;
        this.customerId = customerId;
        this.currency = currency;
        this.items = new HashMap<>();
        this.status = status;
    }


    // State
    public CartId id() {
        return id;
    }

    public CustomerId customerId() {
        return customerId;
    }

    public CartStatus status() {
        return status;
    }

    public List<CartItem> items() {
        return items.values().stream().toList();
    }

    public Optional<CouponCode> appliedCoupon() {
        return Optional.ofNullable(appliedCoupon);
    }

    public Money subtotal() {
        return items.values().stream()
                .map(CartItem::lineTotal)
                .reduce(Money.zero(currency), Money::add);
    }

    public boolean empty() {
        return items.isEmpty();
    }

    public Currency currency() {
        return currency;
    }

    // Operations
    public void addItem(ProductId productId, String productName,
            Price unitPrice, Quantity quantity) {
        ensureActive();
        if (items.containsKey(productId)) {
            items.get(productId).increaseQuantity(quantity);
        } else {
            var newItem = new CartItem(productId, productName, unitPrice, quantity);
            items.put(productId, newItem);
        }
    }

    public void changeItemQuantity(ProductId productId, Quantity newQuantity) {
        ensureActive();
        if (!items.containsKey(productId)) {
            throw new IllegalArgumentException("Cart item not found");
        }
        items.get(productId).changeQuantity(newQuantity);
    }

    public void removeItem(ProductId productId) {
        ensureActive();
        requireItem(productId);
        items.remove(productId);
    }

    public void checkout() {
        ensureActive();
        if (empty()) throw new IllegalStateException("Cannot checkout an empty cart");
        status = CartStatus.CHECKED_OUT;
    }

    public void applyCoupon(CouponCode couponCode) {
        ensureActive();
        this.appliedCoupon = couponCode;
    }

    public void removeCoupon() {
        ensureActive();
        this.appliedCoupon = null;
    }

    // Validate
    public void ensureActive() {
        if (status != CartStatus.ACTIVE) throw new IllegalArgumentException("Cart is not active");
    }

    private void requireItem(ProductId productId) {
        if (!items.containsKey(productId)) {
            throw new IllegalArgumentException("Cart item not found");
        }
    }

}
