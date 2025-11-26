package com.example.cakefactory.bootstrap;

import com.example.cakefactory.customer.entity.Customer;
import com.example.cakefactory.customer.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminBootstrap implements CommandLineRunner {

    private final CustomerRepository customerRepository;

    public AdminBootstrap(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        // e-mail админа, по которому будем искать/логиниться
        String adminEmail = "admin@cakefactory.local";

        // если уже есть – ничего не делаем
        if (customerRepository.findByEmail(adminEmail).isPresent()) {
            return;
        }

        Customer admin = new Customer();
        admin.setName("Admin");
        admin.setEmail(adminEmail);
        admin.setPhone("+37300000000");
        // В учебном проекте можно оставить в открытом виде.
        // В бою здесь должен быть пароль в хэше.
        admin.setPassword("admin");
        admin.setRole("ADMIN");

        customerRepository.save(admin);
    }
}
