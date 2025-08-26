package com.tonny.cola.order.client.dto;


import java.io.Serializable;

public class OrderDTO implements Serializable {
    private String customerName;
    private String status;

    // getter/setter
    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
