package com.tonny.ordercqrs.controller;

import com.tonny.ordercqrs.command.application.OrderCommandService;
import com.tonny.ordercqrs.query.application.OrderQueryService;
import com.tonny.ordercqrs.query.dto.OrderView;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderCommandService commandService;
    private final OrderQueryService queryService;

    public OrderController(OrderCommandService commandService, OrderQueryService queryService) {
        this.commandService = commandService;
        this.queryService = queryService;
    }

    @PostMapping
    public String create(@RequestParam String customerName) {
        return commandService.createOrder(customerName);
    }

    @GetMapping("/{id}")
    public OrderView get(@PathVariable String id) {
        return queryService.getOrder(id);
    }
}
