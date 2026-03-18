package io.kite.ecommerce.cart.infra;

import io.kite.ecommerce.cart.domain.model.Cart;
import io.kite.ecommerce.cart.domain.model.vo.CartId;
import io.kite.ecommerce.cart.domain.port.CartRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryCartRepositoryImpl implements CartRepository {

    private final Map<CartId, Cart> carts = new HashMap<>();

    @Override
    public Optional<Cart> findById(CartId cartId) {
        Cart cart = carts.get(cartId);
        Cart cloneCart = null;
        if (cart != null) {
            cloneCart = new Cart(cartId, cart.customerId(), cart.currency(), cart.status());
        }
        return Optional.ofNullable(cloneCart);
    }

    @Override
    public Cart save(Cart cart) {
        return carts.put(cart.id(), cart);
    }
}
