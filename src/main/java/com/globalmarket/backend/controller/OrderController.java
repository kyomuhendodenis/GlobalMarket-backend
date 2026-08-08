package com.globalmarket.backend.controller;

import com.globalmarket.backend.dto.OrderRequest;
import com.globalmarket.backend.model.Order;
import com.globalmarket.backend.repository.OrderRepository;
import com.globalmarket.backend.service.OrderService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final OrderRepository orderRepository;
    private final OrderService orderService;

    public OrderController(
            OrderRepository orderRepository,
            OrderService orderService
    ) {
        this.orderRepository = orderRepository;
        this.orderService = orderService;
    }

    // Get all customer orders
    @GetMapping
    public List<Order> getOrders() {

        return orderRepository.findAll();
    }

    // Create order
    @PostMapping
    public Order createOrder(
            @RequestBody OrderRequest request
    ) {

        return orderService.createOrder(request);
    }

    // Update order status
    @PutMapping("/{id}/status")
    public Order updateStatus(
            @PathVariable Long id,
            @RequestParam String status
    ) {

        Order order = orderRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Order not found")
                );

        order.setStatus(status);

        return orderRepository.save(order);
    }

    // Delete order
    @DeleteMapping("/{id}")
    public String deleteOrder(
            @PathVariable Long id
    ) {

        orderRepository.deleteById(id);

        return "Order deleted";
    }
}