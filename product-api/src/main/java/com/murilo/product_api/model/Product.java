package com.murilo.product_api.model;

import java.util.UUID;

public class Product {
    private String name;
    private double price;
    private String id;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.id = UUID.randomUUID().toString();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getId() {
        return id;
    }
}
