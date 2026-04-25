package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    public OrderService(OrderRepository orderRepo,
                        ProductRepository productRepo,
                        CustomerRepository customerRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.customerRepo = customerRepo;
    }

    public Order createOrder(Customer customer, List<OrderDetail> details) {

        // lưu customer
        Customer savedCustomer = customerRepo.save(customer);

        Order order = new Order();
        order.setCustomer(savedCustomer);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("PENDING");

        double total = 0;

        for (OrderDetail d : details) {
            Product product = productRepo.findById(d.getProduct().getProductId()).orElseThrow();

            d.setPrice(product.getPrice());
            d.setOrder(order);

            total += product.getPrice() * d.getQuantity();
        }

        order.setTotalAmount(total);
        order.setOrderDetails(details);

        return orderRepo.save(order);
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }
}