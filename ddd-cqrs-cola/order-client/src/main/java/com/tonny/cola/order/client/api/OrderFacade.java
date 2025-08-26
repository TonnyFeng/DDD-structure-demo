package com.tonny.cola.order.client.api;

import com.tonny.cola.order.client.dto.OrderDTO;

public interface OrderFacade {
    String createOrder(OrderDTO dto);

    OrderDTO getById(String id);
}
