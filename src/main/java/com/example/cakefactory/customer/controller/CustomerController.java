package com.example.cakefactory.customer.controller;

import com.example.cakefactory.customer.entity.Customer;
import com.example.cakefactory.customer.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // РЕГИСТРАЦИЯ: POST /api/customers
    @PostMapping
    public Customer register(@RequestBody RegisterRequest request) {
        return customerService.register(
                request.getName(),
                request.getEmail(),
                request.getPhone(),
                request.getPassword()
        );
    }

    // (опционально) список всех клиентов – удобно для админки / отладки
    @GetMapping
    public List<Customer> listAll() {
        return customerService.findAll();
    }

    // (опционально) получить конкретного клиента по id
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return customerService.findById(id);
    }
    @PatchMapping("/{id}/role")
    public Customer changeRole(@PathVariable Long id,
                               @RequestParam String role) {
        return customerService.updateRole(id, role);
    }
}
