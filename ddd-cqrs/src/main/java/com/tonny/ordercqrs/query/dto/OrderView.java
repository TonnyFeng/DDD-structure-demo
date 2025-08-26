package com.tonny.ordercqrs.query.dto;

public class OrderView {
    public String id;
    public String customerName;
    public String status;

    public OrderView(String id, String customerName, String status) {
        this.id = id;
        this.customerName = customerName;
        this.status = status;
    }
}
