package com.example.cakefactory.payment.controller;

import com.example.cakefactory.payment.entity.Payment;
import com.example.cakefactory.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentRestController {

    private final PaymentService paymentService;

    public PaymentRestController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    /**
     * Оплата заказа картой с фронта payment.html
     * POST /api/payments/pay-by-card/{orderId}
     */
    @PostMapping("/pay-by-card/{orderId}")
    public ResponseEntity<PaymentResponse> payByCard(
            @PathVariable Long orderId,
            @Valid @RequestBody CardPaymentForm form
    ) {
        Payment payment = paymentService.createAndConfirmPayment(orderId, form);

        PaymentResponse dto = new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getMethod(),
                payment.getStatus().name()
        );

        return ResponseEntity.ok(dto);
    }

    /**
     * Простой DTO для ответа на фронт
     */
    public static class PaymentResponse {
        private Long id;
        private Long orderId;
        private java.math.BigDecimal amount;
        private String currency;
        private String method;
        private String status;

        public PaymentResponse(Long id, Long orderId,
                               java.math.BigDecimal amount,
                               String currency,
                               String method,
                               String status) {
            this.id = id;
            this.orderId = orderId;
            this.amount = amount;
            this.currency = currency;
            this.method = method;
            this.status = status;
        }

        public Long getId() { return id; }
        public Long getOrderId() { return orderId; }
        public java.math.BigDecimal getAmount() { return amount; }
        public String getCurrency() { return currency; }
        public String getMethod() { return method; }
        public String getStatus() { return status; }
    }
    @GetMapping
    public List<PaymentResponse> listPayments(
            @RequestParam(required = false) Long orderId
    ) {
        List<Payment> payments = paymentService.listPayments(orderId);
        return payments.stream()
                .map(this::toDto)
                .toList();
    }
    private PaymentResponse toDto(Payment p) {
        return new PaymentResponse(
                p.getId(),
                p.getOrderId(),
                p.getAmount(),
                p.getCurrency(),
                p.getMethod(),
                p.getStatus().name()
        );
    }
}
