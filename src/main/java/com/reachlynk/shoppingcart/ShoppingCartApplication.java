package com.reachlynk.shoppingcart;

import java.math.BigDecimal;

public class ShoppingCartApplication {

    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        Product laptop = new Product(
                "P100",
                "Laptop",
                new BigDecimal("799.99")
        );

        Product mouse = new Product(
                "P200",
                "Wireless Mouse",
                new BigDecimal("24.50")
        );

        cart.addProduct(laptop, 1);
        cart.addProduct(mouse, 2);

        System.out.println("==================================");
        System.out.println("     REACHLYNK SHOPPING CART");
        System.out.println("==================================");

        for (CartItem item : cart.getItems()) {

            BigDecimal lineTotal = item.getProduct().getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            System.out.printf(
                    "%s | Qty: %d | Line total: $%s%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    lineTotal
            );
        }

        System.out.println("----------------------------------");
        System.out.println("Subtotal: $" + cart.calculateSubtotal());
        System.out.println("==================================");
    }
}

