package app.adapter.persistence;

import app.domain.entity.Order;
import app.domain.repository.OrderRepository;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Saving order to database: " + order);
    }
}