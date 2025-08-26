package com.example.hexorder.adapter.out.db;

import com.example.hexorder.domain.Order;
import com.example.hexorder.port.out.OrderRepository;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryOrderRepository implements OrderRepository {
    private final Map<String, Order> db = new ConcurrentHashMap<>();

    @Override
    public void save(Order order) {
        db.put(order.getId(), order);
    }

    @Override
    public Order findById(String id) {
        return db.get(id);
    }
}