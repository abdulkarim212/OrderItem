package com.example.interviewdemo.controller;

import com.example.interviewdemo.entity.Order;
import com.example.interviewdemo.repository.OrderRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }


    @PostMapping
    public Order create(@Valid @RequestBody Order order) {
        order.getItems().forEach(i -> i.setOrder(order));
        return orderRepository.save(order);
    }


    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }


    @GetMapping
    public Page<Order> list(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }


    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @RequestBody Order order) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        existing.setOrderNo(order.getOrderNo());
        existing.getItems().clear();

        order.getItems().forEach(i -> {
            i.setOrder(existing);
            existing.getItems().add(i);
        });

        return orderRepository.save(existing);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        orderRepository.deleteById(id);
    }
}
