package io.kite.ecommerce.cart.domain.port;

import io.kite.ecommerce.cart.domain.model.Cart;
import io.kite.ecommerce.cart.domain.model.vo.CartId;

import java.util.Optional;

public interface CartRepository {

    Optional<Cart> findById(CartId cartId);

    Cart save(Cart cart);

}
