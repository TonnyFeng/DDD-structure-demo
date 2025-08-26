package com.tonny.ordercqrs.command.infrastructure;

import com.tonny.ordercqrs.command.domain.model.Order;
import com.tonny.ordercqrs.command.domain.repository.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    public static final ConcurrentHashMap<String, Order> STORE = new ConcurrentHashMap<>();

    @Override
    public void save(Order order) {
        STORE.put(order.getId(), order);
    }
}