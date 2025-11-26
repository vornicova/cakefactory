package com.example.cakefactory.auth;

import com.example.cakefactory.customer.controller.LoginRequest;
import com.example.cakefactory.customer.entity.Customer;
import com.example.cakefactory.customer.service.CustomerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final CustomerService customerService;

    public AuthController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/login")
    public Customer login(@RequestBody LoginRequest request) {
        Customer customer = customerService.login(
                request.getPhone(),
                request.getPassword()
        );
        // не отдаём пароль на фронт
        customer.setPassword(null);
        return customer;
    }
}
