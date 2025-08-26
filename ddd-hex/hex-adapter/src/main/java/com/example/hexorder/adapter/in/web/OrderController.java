package com.example.hexorder.adapter.in.web;

import com.example.hexorder.domain.Order;
import com.example.hexorder.port.in.CreateOrderUseCase;
import com.example.hexorder.port.out.OrderRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final CreateOrderUseCase createOrderUseCase;
    private final OrderRepository repository;

    public OrderController(CreateOrderUseCase createOrderUseCase, OrderRepository repository) {
        this.createOrderUseCase = createOrderUseCase;
        this.repository = repository;
    }

    @PostMapping
    public String create(@RequestBody String customerName) {
        return createOrderUseCase.create(customerName);
    }

    @GetMapping("/{id}")
    public Order get(@PathVariable String id) {
        return repository.findById(id);
    }
}