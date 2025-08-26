package com.example.hexorder.domain;

public class Order {
    private final String id;
    private final String customerName;

    public Order(String id, String customerName) {
        this.id = id;
        this.customerName = customerName;
    }

    public String getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }
}