package com.example.order_service.controller;

import com.example.order_service.model.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Order Service is healthy");
    }

    @GetMapping("/getAll")
    public List<Order> getOrders() {
        return getAllOrders();
    }

    //Crete list of orders and return
    private List<Order> getAllOrders() {;
        return List.of(
                new Order("101", "Laptop", 1, 1200.00),
                new Order("102", "Smartphone", 2, 800.00),
                new Order("103", "Tablet", 1, 400.00)
        );
    }
}
