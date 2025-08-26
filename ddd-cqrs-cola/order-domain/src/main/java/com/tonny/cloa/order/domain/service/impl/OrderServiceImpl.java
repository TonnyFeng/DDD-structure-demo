package com.tonny.cloa.order.domain.service.impl;

import com.tonny.cloa.order.domain.model.Order;
import com.tonny.cloa.order.domain.repository.OrderRepository;
import com.tonny.cloa.order.domain.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository repository;

    public OrderServiceImpl(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public String create(String customerName) {
        String id = UUID.randomUUID().toString();
        Order order = new Order(id, customerName, "CREATED");
        repository.save(order);
        return id;
    }

    @Override
    public Order getById(String id) {
        return repository.findById(id);
    }
}