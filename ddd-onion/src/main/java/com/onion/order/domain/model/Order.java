package com.onion.order.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private Long id;
    private String customerName;
    private List<OrderItem> items;
    private LocalDateTime createdAt;

    public Order(String customerName, List<OrderItem> items) {
        this.customerName = customerName;
        this.items = items;
        this.createdAt = LocalDateTime.now();
    }

    public BigDecimal totalAmount() {
        return items.stream()
                    .map(OrderItem::totalPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}