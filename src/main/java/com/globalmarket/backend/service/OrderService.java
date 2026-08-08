package com.globalmarket.backend.service;

import com.globalmarket.backend.dto.OrderItemRequest;
import com.globalmarket.backend.dto.OrderRequest;
import com.globalmarket.backend.model.Order;
import com.globalmarket.backend.model.OrderItem;
import com.globalmarket.backend.repository.OrderRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order createOrder(OrderRequest request) {

        Order order = new Order();

        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());
        order.setCustomerPhone(request.getCustomerPhone());
        order.setTotalPrice(request.getTotalPrice());

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.getItems()) {

            OrderItem item = new OrderItem();

            item.setProductName(itemRequest.getProductName());
            item.setPrice(itemRequest.getPrice());
            item.setQuantity(itemRequest.getQuantity());

            item.setOrder(order);

            items.add(item);
        }

        order.setItems(items);

        return orderRepository.save(order);
    }

    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}