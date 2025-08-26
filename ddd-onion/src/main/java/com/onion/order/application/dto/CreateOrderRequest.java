package com.onion.order.application.dto;

import java.util.List;
import java.math.BigDecimal;

public class CreateOrderRequest {
    public String customerName;
    public List<ItemDto> items;

    public static class ItemDto {
        public String productName;
        public BigDecimal price;
        public int quantity;
    }
}