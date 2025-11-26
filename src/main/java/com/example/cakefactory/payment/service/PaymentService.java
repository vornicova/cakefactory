package com.example.cakefactory.payment.service;

import com.example.cakefactory.order.entity.Order;
import com.example.cakefactory.order.service.OrderService;
import com.example.cakefactory.payment.controller.CardPaymentForm;
import com.example.cakefactory.payment.entity.Payment;
import com.example.cakefactory.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderService orderService;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderService orderService) {
        this.paymentRepository = paymentRepository;
        this.orderService = orderService;
    }

    @Transactional
    public Payment createAndConfirmPayment(Long orderId, CardPaymentForm form) {
        // 1. Получаем заказ (используем твой метод getById)
        Order order = orderService.getOrderById(orderId);

        // 2. Берём сумму из заказа (totalPrice)
        BigDecimal amount = order.getTotalPrice();
        if (amount == null) {
            throw new IllegalStateException("Order totalPrice is null for orderId=" + orderId);
        }

        // 3. Создаём платёж
        Payment payment = new Payment(orderId, amount);

        // 4. Псевдо-процессинг карты
        boolean paymentOk = fakeChargeCard(form, amount);

        if (!paymentOk) {
            payment.setStatus(Payment.Status.FAILED);
            paymentRepository.save(payment);
            throw new IllegalStateException("Payment failed");
        }

        // 5. Подтверждаем платёж
        payment.setStatus(Payment.Status.CONFIRMED);
        payment.setConfirmedAt(LocalDateTime.now());
        payment.setCardHolder(form.getCardHolder());
        payment.setMaskedCardNumber(maskCard(form.getCardNumber()));

        Payment saved = paymentRepository.save(payment);

        // 6. Можно обновить статус заказа на PAID (если хочешь)
        orderService.updateStatus(orderId, "PAID");

        return saved;
    }

    private boolean fakeChargeCard(CardPaymentForm form, BigDecimal amount) {
        // здесь будет интеграция с реальным провайдером, пока заглушка
        return true;
    }

    private String maskCard(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        return "**** **** **** " + last4;
    }
    public List<Payment> listPayments(Long orderId) {
        if (orderId != null) {
            return paymentRepository.findByOrderId(orderId);
        }
        return paymentRepository.findAll();
    }
}
