package app.domain.entity;

import java.math.BigDecimal;
import java.util.List;

public class Order {
    private String customerName;
    private List<OrderItem> items;

    public Order(String customerName, List<OrderItem> items) {
        this.customerName = customerName;
        this.items = items;
    }

    public BigDecimal totalAmount() {
        return items.stream()
                    .map(OrderItem::totalPrice)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}