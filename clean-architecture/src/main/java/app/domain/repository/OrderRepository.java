package app.domain.repository;

import app.domain.entity.Order;

public interface OrderRepository {
    void save(Order order);
}