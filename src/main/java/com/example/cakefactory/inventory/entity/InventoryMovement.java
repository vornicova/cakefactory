package com.example.cakefactory.inventory.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "inventory_movements")
public class InventoryMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ingredient_id")
    private InventoryIngredient ingredient;

    // +кол-во — приход, -кол-во — расход
    private BigDecimal amount;

    // ORDER, MANUAL, WASTE и т.п.
    private String reason;

    private Long orderId; // если привязано к заказу
    private LocalDateTime createdAt;

    public InventoryMovement() {
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    // --- getters/setters --- //

    public Long getId() {
        return id;
    }

    public InventoryIngredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(InventoryIngredient ingredient) {
        this.ingredient = ingredient;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
