package com.onion.order.application.service;

import com.onion.order.application.dto.CreateOrderRequest;
import com.onion.order.domain.model.Order;
import com.onion.order.domain.model.OrderItem;
import com.onion.order.domain.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderApplicationService {
    private final OrderRepository orderRepository;

    public OrderApplicationService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void createOrder(CreateOrderRequest request) {
        List<OrderItem> items = request.items.stream()
            .map(i -> new OrderItem(i.productName, i.price, i.quantity))
            .collect(Collectors.toList());
        Order order = new Order(request.customerName, items);
        orderRepository.save(order);
    }
}