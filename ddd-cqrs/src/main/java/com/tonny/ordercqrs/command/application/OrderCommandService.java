package com.tonny.ordercqrs.command.application;

import com.tonny.ordercqrs.command.domain.model.Order;
import com.tonny.ordercqrs.command.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderCommandService {
    private final OrderRepository repository;

    public OrderCommandService(OrderRepository repository) {
        this.repository = repository;
    }

    public String createOrder(String customerName) {
        String id = UUID.randomUUID().toString();
        Order order = new Order(id, customerName);
        repository.save(order);
        return id;
    }
}
