package com.example.hexorder.port.out;

import com.example.hexorder.domain.Order;

public interface OrderRepository {
    void save(Order order);

    Order findById(String id);
}