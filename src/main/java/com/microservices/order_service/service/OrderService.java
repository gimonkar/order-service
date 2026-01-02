package com.microservices.order_service.service;

import com.microservices.order_service.model.Order;
import com.microservices.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public void createOrder(Order order) {
        repository.save(order);
    }

    public List<Order> getOrders() {
        return repository.findAll();
    }
}
