package io.kite.ecommerce.cart.app.command;

import java.math.BigDecimal;

public record AddItemToCartCommand(
        String cartId,
        String productId,
        String productName,
        BigDecimal unitPrice,
        String currency,
        int quantity
) {}
