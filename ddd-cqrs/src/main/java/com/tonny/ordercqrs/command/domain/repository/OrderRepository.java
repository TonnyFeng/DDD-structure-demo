package com.tonny.ordercqrs.command.domain.repository;

import com.tonny.ordercqrs.command.domain.model.Order;

public interface OrderRepository {
    void save(Order order);
}