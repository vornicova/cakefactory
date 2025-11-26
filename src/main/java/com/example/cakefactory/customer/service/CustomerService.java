package com.example.cakefactory.customer.service;

import com.example.cakefactory.customer.entity.Customer;
import com.example.cakefactory.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // РЕГИСТРАЦИЯ
    public Customer register(String name, String email, String phone, String password) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password is required");
        }

        customerRepository.findByEmail(email).ifPresent(c -> {
            throw new IllegalArgumentException("Email already in use");
        });

        if (phone != null && !phone.isBlank()) {
            customerRepository.findByPhone(phone).ifPresent(c -> {
                throw new IllegalArgumentException("Phone already in use");
            });
        }

        Customer customer = new Customer(
                name,
                email,
                phone,
                password,   // потом можно заменить на хэш
                "USER"      // или "CUSTOMER", главное везде одинаково
        );

        return customerRepository.save(customer);
    }


    public Customer login(String phone, String password) {
        Customer customer = customerRepository.findByPhone(phone)
                .orElseThrow(() -> new IllegalArgumentException("Invalid phone or password"));

        if (!customer.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid phone or password");
        }

        return customer;
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found: " + id));
    }

    public Customer updateRole(Long id, String role) {
        Customer customer = findById(id);
        customer.setRole(role);
        return customerRepository.save(customer);
    }

}
