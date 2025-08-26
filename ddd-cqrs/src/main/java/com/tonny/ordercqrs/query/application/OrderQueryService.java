package com.tonny.ordercqrs.query.application;

import com.tonny.ordercqrs.command.domain.model.Order;
import com.tonny.ordercqrs.command.infrastructure.OrderRepositoryImpl;
import com.tonny.ordercqrs.query.dto.OrderView;
import org.springframework.stereotype.Service;

@Service
public class OrderQueryService {
    public OrderView getOrder(String id) {
        Order order = OrderRepositoryImpl.STORE.get(id);
        if (order == null) {
            return null;
        }
        return new OrderView(order.getId(), order.getCustomerName(), order.getStatus());
    }
}
