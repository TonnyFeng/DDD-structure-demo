package com.onion.order.infrastructure.repository;

import com.onion.order.domain.model.Order;
import com.onion.order.domain.repository.OrderRepository;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Simulating DB save: " + order);
    }
}