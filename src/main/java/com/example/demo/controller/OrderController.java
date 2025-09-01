package com.example.demo.controller;

import com.example.demo.model.CustomerOrder;
import com.example.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    // POST /api/orders
    @PostMapping
    public CustomerOrder placeOrder(@RequestBody CustomerOrder order) {
        order.setOrderDate(LocalDateTime.now());

        // Check if items exist
        if (order.getItems() != null) {
            order.getItems().forEach(item -> item.setOrder(order));
        }

        return orderRepository.save(order);
    }

    // GET /api/orders
    @GetMapping
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }
}


