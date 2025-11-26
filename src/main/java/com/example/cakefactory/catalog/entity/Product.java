package com.example.cakefactory.catalog.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "product") // можно без этого, но так явнее
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Название: "Pink Berry Mousse"
    private String name;

    // Короткое описание начинки
    private String description;

    // Базовая цена
    private BigDecimal basePrice;

    // Категория: "CAKE", "CUPCAKE", "PASTRY" и т.п.
    private String category;

    // Доступен ли к заказу
    private boolean active = true;

    // Ссылка на картинку (например: /images/products/pink-berry-mousse.jpg)
    private String imageUrl;

    public Product() {
    }

    public Product(String name,
                   String description,
                   BigDecimal basePrice,
                   String category,
                   boolean active) {
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.category = category;
        this.active = active;
    }

    public Product(String name,
                   String description,
                   BigDecimal basePrice,
                   String category,
                   boolean active,
                   String imageUrl) {
        this(name, description, basePrice, category, active);
        this.imageUrl = imageUrl;
    }

    // --- геттеры и сеттеры ---

    public Long getId() {
        return id;
    }

    // нужен, чтобы в сервисе можно было делать setId(null)
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(BigDecimal basePrice) {
        this.basePrice = basePrice;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
