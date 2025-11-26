package com.example.cakefactory.common;

import com.example.cakefactory.catalog.entity.Product;
import com.example.cakefactory.catalog.repository.ProductRepository;
import com.example.cakefactory.customer.entity.Customer;
import com.example.cakefactory.customer.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CustomerRepository customerRepository;

    public DataInitializer(ProductRepository productRepository,
                           CustomerRepository customerRepository) {
        this.productRepository = productRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public void run(String... args) {
        initAdmin();
        initProducts();
    }

    private void initAdmin() {
        String adminEmail = "admin@cakefactory.local";

        customerRepository.findByEmail(adminEmail)
                .orElseGet(() -> {
                    Customer admin = new Customer();
                    admin.setName("Admin");
                    admin.setEmail(adminEmail);
                    admin.setPhone("+37360000000");
                    admin.setPassword("admin");   // для лабы ок
                    admin.setRole("ADMIN");
                    return customerRepository.save(admin);
                });
    }

    private void initProducts() {
        if (productRepository.count() > 0) {
            // если уже есть продукты – ничего не добавляем
            return;
        }

        // 1. Классический клубничный торт
        Product p1 = new Product();
        p1.setName("Strawberry Cloud Cake");
        p1.setDescription("Ванильный бисквит, клубничное конфи, крем-чиз и свежие ягоды.");
        p1.setCategory("CAKE");
        p1.setBasePrice(BigDecimal.valueOf(380));
        p1.setActive(true);
        p1.setImageUrl("https://images.pexels.com/photos/291528/pexels-photo-291528.jpeg?auto=compress&cs=tinysrgb&w=600");

        // 2. Ягодный дрип-торт
        Product p2 = new Product();
        p2.setName("Berry Drip Cake");
        p2.setDescription("Шоколадный бисквит, малиновое конфи, сливочный ганаш и ягодный дрип.");
        p2.setCategory("CAKE");
        p2.setBasePrice(BigDecimal.valueOf(450));
        p2.setActive(true);
        p2.setImageUrl("https://images.pexels.com/photos/291528/pexels-photo-291528.jpeg?auto=compress&cs=tinysrgb&w=600");

        // 3. Красный бархат
        Product p3 = new Product();
        p3.setName("Raspberry Velvet");
        p3.setDescription("Красный бархат, малиновый слой и сливочный крем.");
        p3.setCategory("CAKE");
        p3.setBasePrice(BigDecimal.valueOf(420));
        p3.setActive(true);
        p3.setImageUrl("https://images.pexels.com/photos/4109992/pexels-photo-4109992.jpeg?auto=compress&cs=tinysrgb&w=600");

        // 4. Ассорти ванильных капкейков
        Product p4 = new Product();
        p4.setName("Vanilla Cupcake Trio");
        p4.setDescription("Нежные ванильные капкейки с кремом и ягодами.");
        p4.setCategory("CUPCAKE");
        p4.setBasePrice(BigDecimal.valueOf(90));
        p4.setActive(true);
        p4.setImageUrl("https://images.pexels.com/photos/4109992/pexels-photo-4109992.jpeg?auto=compress&cs=tinysrgb&w=600");

        // 5. Шоколадные макаронс
        Product p5 = new Product();
        p5.setName("Chocolate Macarons");
        p5.setDescription("Французские макаронс с шоколадным ганашем.");
        p5.setCategory("PASTRY");
        p5.setBasePrice(BigDecimal.valueOf(25));
        p5.setActive(true);
        p5.setImageUrl("https://images.pexels.com/photos/827513/pexels-photo-827513.jpeg?auto=compress&cs=tinysrgb&w=600");

        // 6. Лимонные тарталетки
        Product p6 = new Product();
        p6.setName("Lemon Tartlets");
        p6.setDescription("Песочная тарталетка с лимонным курдом и безе.");
        p6.setCategory("PASTRY");
        p6.setBasePrice(BigDecimal.valueOf(70));
        p6.setActive(true);
        p6.setImageUrl("https://images.pexels.com/photos/291528/pexels-photo-291528.jpeg?auto=compress&cs=tinysrgb&w=600");

        productRepository.save(p1);
        productRepository.save(p2);
        productRepository.save(p3);
        productRepository.save(p4);
        productRepository.save(p5);
        productRepository.save(p6);
    }
}
