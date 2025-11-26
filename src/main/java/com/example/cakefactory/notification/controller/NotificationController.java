package com.example.cakefactory.notification.controller;

import com.example.cakefactory.notification.entity.Notification;
import com.example.cakefactory.notification.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // /api/notifications?customerId=1
    // /api/notifications?orderId=5
    @GetMapping
    public List<Notification> list(
            @RequestParam(required = false) Long customerId,
            @RequestParam(required = false) Long orderId
    ) {
        if (orderId != null) {
            return notificationService.getByOrderId(orderId);
        }
        if (customerId != null) {
            return notificationService.getByCustomerId(customerId);
        }
        return notificationService.getAll();
    }

    @GetMapping("/{id}")
    public Notification getById(@PathVariable Long id) {
        return notificationService.getById(id);
    }
}
