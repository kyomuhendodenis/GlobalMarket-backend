package com.globalmarket.backend.controller;

import com.globalmarket.backend.dto.DashboardStats;
import com.globalmarket.backend.repository.OrderRepository;
import com.globalmarket.backend.repository.ProductRepository;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:3000")
public class DashboardController {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public DashboardController(
            ProductRepository productRepository,
            OrderRepository orderRepository
    ) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/stats")
    public DashboardStats stats() {

        long productCount = productRepository.count();

        long orderCount = orderRepository.count();

        double totalSales = orderRepository.findAll()
                .stream()
                .mapToDouble(order -> order.getTotalPrice())
                .sum();

        return new DashboardStats(
                productCount,
                orderCount,
                totalSales
        );
    }
}