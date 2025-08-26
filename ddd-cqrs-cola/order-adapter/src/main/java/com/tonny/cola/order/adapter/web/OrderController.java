package com.tonny.cola.order.adapter.web;

import com.tonny.cola.order.client.api.OrderFacade;
import com.tonny.cola.order.client.dto.OrderDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderFacade facade;

    public OrderController(OrderFacade facade) {
        this.facade = facade;
    }

    @PostMapping
    public String create(@RequestBody OrderDTO dto) {
        return facade.createOrder(dto);
    }

    @GetMapping("/{id}")
    public OrderDTO get(@PathVariable String id) {
        return facade.getById(id);
    }
}
