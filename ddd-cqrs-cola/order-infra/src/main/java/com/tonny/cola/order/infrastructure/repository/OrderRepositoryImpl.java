package com.tonny.cola.order.infrastructure.repository;

import com.tonny.cloa.order.domain.model.Order;
import com.tonny.cloa.order.domain.repository.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private static final Map<String, Order> db = new ConcurrentHashMap<>();

    @Override
    public void save(Order order) {
        db.put(order.getId(), order);
    }

    @Override
    public Order findById(String id) {
        return db.get(id);
    }
}