package com.tonny.cola.order.app;

import com.tonny.cloa.order.domain.model.Order;
import com.tonny.cloa.order.domain.service.OrderService;
import com.tonny.cola.order.client.api.OrderFacade;
import com.tonny.cola.order.client.dto.OrderDTO;
import org.springframework.stereotype.Service;

@Service
public class OrderFacadeImpl implements OrderFacade {
    private final OrderService orderService;

    public OrderFacadeImpl(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    public String createOrder(OrderDTO dto) {
        return orderService.create(dto.getCustomerName());
    }

    @Override
    public OrderDTO getById(String id) {
        Order order = orderService.getById(id);
        OrderDTO dto = new OrderDTO();
        dto.setCustomerName(order.getCustomerName());
        dto.setStatus(order.getStatus());
        return dto;
    }
}
