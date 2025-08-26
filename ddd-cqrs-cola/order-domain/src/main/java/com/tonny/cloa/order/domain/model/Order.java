package com.tonny.cloa.order.domain.model;

public class Order {
    private String id;
    private String customerName;
    private String status;

    public Order(String id, String customerName, String status) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getStatus() {
        return status;
    }
}
