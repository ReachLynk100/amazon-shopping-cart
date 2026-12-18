package com.reachlynk.shoppingcart;

import java.math.BigDecimal;

public class Product {

    private final String id;
    private final String name;
    private final BigDecimal price;

    public Product(String id, String name, BigDecimal price) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID is required");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Invalid product price value");
        }

        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}

