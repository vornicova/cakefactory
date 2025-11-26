package com.example.cakefactory.order.controller;

import com.example.cakefactory.order.entity.Order;
import com.example.cakefactory.order.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // создать заказ
    @PostMapping
    public Order create(@RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request);
    }

    // получить заказ по id
    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // список заказов (фильтрация по статусу или customerId)
    @GetMapping
    public List<Order> list(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Long customerId
    ) {
        return orderService.list(status, customerId);
    }

    // сменить статус
    @PatchMapping("/{id}/status")
    public Order changeStatus(@PathVariable Long id,
                              @RequestParam String status) {
        return orderService.updateStatus(id, status);
    }
}
