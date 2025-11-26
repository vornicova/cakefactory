package com.example.cakefactory.notification.service;

import com.example.cakefactory.notification.entity.Notification;
import com.example.cakefactory.notification.repository.NotificationRepository;
import com.example.cakefactory.order.entity.Order;
import com.example.cakefactory.payment.entity.Payment;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    // Базовый метод создания + "отправки"
    public Notification createAndSend(String type,
                                      String channel,
                                      String recipient,
                                      String subject,
                                      String body,
                                      Long orderId,
                                      Long customerId) {

        Notification n = new Notification();
        n.setType(type);
        n.setChannel(channel != null ? channel : "SMS");
        n.setRecipient(recipient);
        n.setSubject(subject);
        n.setBody(body);
        n.setOrderId(orderId);
        n.setCustomerId(customerId);
        n.setStatus("PENDING");
        n.setCreatedAt(LocalDateTime.now());

        // тут могла бы быть интеграция с реальным SMS/e-mail
        // для учебного проекта просто считаем, что сразу отправили
        n.setStatus("SENT");
        n.setSentAt(LocalDateTime.now());

        return notificationRepository.save(n);
    }

    // ==== Публичные методы получения уведомлений ====

    public List<Notification> getAll() {
        return notificationRepository.findAll();
    }

    public List<Notification> getByOrderId(Long orderId) {
        return notificationRepository.findByOrderId(orderId);
    }

    public List<Notification> getByCustomerId(Long customerId) {
        return notificationRepository.findByCustomerId(customerId);
    }

    public Notification getById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found: " + id));
    }

    // ==== Удобные методы-обёртки для разных типов уведомлений ====

    /**
     * Уведомление о создании нового заказа.
     */
    public void notifyNewOrder(Long orderId,
                               Long customerId,
                               String customerPhone,
                               java.math.BigDecimal totalPrice) {

        String subject = "Новый заказ #" + orderId;
        String body = "Ваш заказ #" + orderId + " успешно оформлен. " +
                "Примерная сумма: " + (totalPrice != null ? totalPrice.toPlainString() : "—") + " MDL.";

        createAndSend(
                "NEW_ORDER",
                "SMS",
                customerPhone,
                subject,
                body,
                orderId,
                customerId
        );
    }

    /**
     * Уведомление о смене статуса заказа.
     */
    public void notifyOrderStatusChange(Long orderId,
                                        Long customerId,
                                        String customerPhone,
                                        String newStatus) {

        String subject = "Статус вашего заказа #" + orderId;
        String body = "Ваш заказ #" + orderId + " сейчас в статусе: " + newStatus;

        createAndSend(
                "ORDER_STATUS",
                "SMS",
                customerPhone,
                subject,
                body,
                orderId,
                customerId
        );
    }


    /**
     * Уведомление об изменении статуса оплаты.
     */
    public void notifyPaymentStatus(Long orderId,
                                    Long customerId,
                                    String customerPhone,
                                    String paymentStatus) {

        String subject = "Оплата заказа #" + orderId;
        String body = "Статус оплаты заказа #" + orderId + ": " + paymentStatus;

        createAndSend(
                "PAYMENT_STATUS",
                "SMS",
                customerPhone,
                subject,
                body,
                orderId,
                customerId
        );
    }
    public void notifyLowStock(Long ingredientId, String name, BigDecimal stock) {
        String subject = "Низкий остаток ингредиента";
        String body = "Ингредиент \"" + name + "\" (id=" + ingredientId + ") имеет низкий остаток: "
                + stock + ". Пора закупать.";

        // тут можно отправлять на телефон / email администратора,
        // пока просто пишем в notification без привязки к клиенту
        createAndSend(
                "LOW_STOCK",
                "SYSTEM",
                "ADMIN",
                subject,
                body,
                null,
                null
        );
    }

}
