package app.adapter.web;

import app.adapter.persistence.OrderRepositoryImpl;
import app.domain.entity.OrderItem;
import app.usecase.CreateOrderUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;

    public OrderController(OrderRepositoryImpl repository) {
        this.createOrderUseCase = new CreateOrderUseCase(repository);
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody OrderRequest request) {
        List<OrderItem> items = request.toOrderItems();
        createOrderUseCase.execute(request.customerName, items);
        return ResponseEntity.ok("订单已创建");
    }
}

class OrderRequest {
    public String customerName;
    public List<Item> items;

    public List<OrderItem> toOrderItems() {
        return items.stream()
                .map(i -> new OrderItem(i.productName, i.price, i.quantity))
                .toList();
    }

    static class Item {
        public String productName;
        public BigDecimal price;
        public int quantity;
    }
}