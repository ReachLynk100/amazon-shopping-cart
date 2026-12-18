package com.reachlynk.shoppingcart;

import java.math.BigDecimal;

public class Product {

    private final String id;
    private final String name;
    private final BigDecimal price;

    public Product(String id, String name, BigDecimal price) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product ID is necessary");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is necessary");
        }

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Invalid product price");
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

