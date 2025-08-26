package com.tonny.cloa.order.domain.repository;

import com.tonny.cloa.order.domain.model.Order;

public interface OrderRepository {
    void save(Order order);

    Order findById(String id);
}

