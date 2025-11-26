package com.example.cakefactory.notification.repository;

import com.example.cakefactory.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByOrderId(Long orderId);

    List<Notification> findByCustomerId(Long customerId);
}
