package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        return service.createOrder(request.getCustomer(), request.getDetails());
    }

    @GetMapping
    public List<Order> getAll() {
        return service.getAll();
    }
}