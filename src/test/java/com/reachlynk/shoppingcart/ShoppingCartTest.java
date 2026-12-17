package com.reachlynk.shoppingcart;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void shouldAddProductAndCalculateSubtotal() {

        ShoppingCart cart = new ShoppingCart();

        Product book = new Product(
                "B01",
                "Cloud Computing",
                new BigDecimal("30.00")
        );

        cart.addProduct(book, 2);

        assertEquals(
                new BigDecimal("60.00"),
                cart.calculateSubtotal()
        );

        assertFalse(cart.isEmpty());
    }

    @Test
    void shouldIncreaseQuantity() {

        ShoppingCart cart = new ShoppingCart();

        Product keyboard = new Product(
                "K01",
                "Keyboard",
                new BigDecimal("25.00")
        );

        cart.addProduct(keyboard, 1);
        cart.addProduct(keyboard, 2);

        assertEquals(
                3,
                cart.getItems().iterator().next().getQuantity()
        );
    }

    @Test
    void shouldRemoveProduct() {

        ShoppingCart cart = new ShoppingCart();

        Product monitor = new Product(
                "M01",
                "Monitor",
                new BigDecimal("150.00")
        );

        cart.addProduct(monitor, 1);

        assertTrue(cart.removeProduct("M01"));
        assertTrue(cart.isEmpty());
    }

    @Test
    void shouldRejectZeroQuantity() {

        ShoppingCart cart = new ShoppingCart();

        Product headset = new Product(
                "H01",
                "Headset",
                new BigDecimal("40.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> cart.addProduct(headset, 0)
        );
    }

    @Test
    void shouldRejectNegativePrice() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new Product(
                        "X01",
                        "Invalid Product",
                        new BigDecimal("-5.00")
                )
        );
    }
}

