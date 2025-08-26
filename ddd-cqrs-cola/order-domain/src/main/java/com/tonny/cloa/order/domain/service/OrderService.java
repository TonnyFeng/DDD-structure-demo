package com.tonny.cloa.order.domain.service;

import com.tonny.cloa.order.domain.model.Order;

public interface OrderService {
    String create(String customerName);

    Order getById(String id);
}
