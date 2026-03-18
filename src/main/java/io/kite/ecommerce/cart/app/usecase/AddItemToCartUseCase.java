package io.kite.ecommerce.cart.app.usecase;

import io.kite.ecommerce.cart.app.command.AddItemToCartCommand;
import io.kite.ecommerce.cart.domain.model.Cart;
import io.kite.ecommerce.cart.domain.model.vo.CartId;
import io.kite.ecommerce.cart.domain.model.vo.Price;
import io.kite.ecommerce.cart.domain.model.vo.ProductId;
import io.kite.ecommerce.cart.domain.model.vo.Quantity;
import io.kite.ecommerce.cart.domain.port.CartRepository;
import io.kite.ecommerce.shared.domain.Money;

import java.util.Currency;

public class AddItemToCartUseCase {

    private final CartRepository cartRepository;

    public AddItemToCartUseCase(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public void execute(AddItemToCartCommand command) {
        Cart cart = cartRepository.findById(new CartId(command.cartId()))
                .orElseThrow(() -> new IllegalArgumentException("Cart not found"));
        cart.addItem(
                new ProductId(command.productId()),
                command.productName(),
                new Price(Money.of(command.unitPrice(),
                        Currency.getInstance(command.currency()))),
                new Quantity(command.quantity())
        );
        cartRepository.save(cart);
    }
}
