package com.example.hexorder.application;

import com.example.hexorder.domain.Order;
import com.example.hexorder.port.in.CreateOrderUseCase;
import com.example.hexorder.port.out.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService implements CreateOrderUseCase {
    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    @Override
    public String create(String customerName) {
        String id = UUID.randomUUID().toString();
        Order order = new Order(id, customerName);
        repository.save(order);
        return id;
    }
}