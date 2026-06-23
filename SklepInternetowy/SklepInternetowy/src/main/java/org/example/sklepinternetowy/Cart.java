package org.example.sklepinternetowy;

import lombok.Getter;
import org.example.sklepinternetowy.model.Item;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
@Getter
public class Cart {
    private List<CartItem> cartItems = new ArrayList<>();
    private int counter = 0;
    private BigDecimal sum = BigDecimal.ZERO;

    private Optional<CartItem> getCartItemByItem(Item item) {
        return cartItems.stream()
                .filter(ci -> ci.isEquals(item))
                .findFirst();
    }

    public void addItem(Item item) {
        getCartItemByItem(item).ifPresentOrElse(
                CartItem::increaseCounter,
                () -> cartItems.add(new CartItem(item))
        );
        recalculatePriceAndCounter();
    }

    public void removeItem(Item item) {
        getCartItemByItem(item).ifPresent(ci -> {
            ci.decreaseCounter();
            if (ci.hasZeroItems()) {
                cartItems.remove(ci);
            }
            recalculatePriceAndCounter();
        });
    }

    public void removeAllUnits(Item item) {
        getCartItemByItem(item).ifPresent(ci -> {
            cartItems.remove(ci);
            recalculatePriceAndCounter();
        });
    }

    private void recalculatePriceAndCounter() {
        this.counter = cartItems.stream()
                .map(CartItem::getCounter)
                .reduce(0, Integer::sum);

        this.sum = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void clearCart() {
        cartItems.clear();
        counter = 0;
        sum = java.math.BigDecimal.ZERO;
    }
}