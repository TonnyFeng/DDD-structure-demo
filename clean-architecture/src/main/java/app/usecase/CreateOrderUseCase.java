package app.usecase;

import app.domain.entity.Order;
import app.domain.entity.OrderItem;
import app.domain.repository.OrderRepository;

import java.util.List;

public class CreateOrderUseCase {
    private final OrderRepository orderRepository;

    public CreateOrderUseCase(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void execute(String customerName, List<OrderItem> items) {
        Order order = new Order(customerName, items);
        orderRepository.save(order);
    }
}