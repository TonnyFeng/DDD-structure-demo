package com.onion.order.domain.model;

import java.math.BigDecimal;

public class OrderItem {
    private String productName;
    private BigDecimal price;
    private int quantity;

    public OrderItem(String productName, BigDecimal price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public BigDecimal totalPrice() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}