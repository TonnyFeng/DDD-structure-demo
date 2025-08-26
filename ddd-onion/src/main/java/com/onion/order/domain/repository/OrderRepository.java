package com.onion.order.domain.repository;

import com.onion.order.domain.model.Order;

public interface OrderRepository {
    void save(Order order);
}