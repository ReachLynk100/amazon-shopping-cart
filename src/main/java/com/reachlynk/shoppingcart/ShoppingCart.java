package com.reachlynk.shoppingcart;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCart {

    private final Map<String, CartItem> items = new LinkedHashMap<>();

    public void addProduct(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid product or quantity");
        }

        CartItem existing = items.get(product.getId());

        if (existing == null) {
            items.put(product.getId(), new CartItem(product, quantity));
        } else {
            existing.increaseQuantity(quantity);
        }
    }

    public boolean removeProduct(String productId) {
        return items.remove(productId) != null;
    }

    public Collection<CartItem> getItems() {
        return items.values();
    }

    public BigDecimal calculateSubtotal() {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (CartItem item : items.values()) {

            BigDecimal total = item.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            subtotal = subtotal.add(total);
        }

        return subtotal;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

