package com.example.cakefactory.payment.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/orders/{orderId}/payment")
public class PaymentController {

    @GetMapping
    public String redirectToPaymentPage(@PathVariable Long orderId) {
        // редирект на статическую страницу оплаты
        return "redirect:/payment.html?orderId=" + orderId;
    }
}
