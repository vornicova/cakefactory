package com.example.cakefactory.inventory.service;

import com.example.cakefactory.inventory.entity.InventoryIngredient;
import com.example.cakefactory.inventory.entity.InventoryMovement;
import com.example.cakefactory.inventory.repository.InventoryIngredientRepository;
import com.example.cakefactory.inventory.repository.InventoryMovementRepository;
import com.example.cakefactory.notification.service.NotificationService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class InventoryService {

    private final InventoryIngredientRepository ingredientRepository;
    private final InventoryMovementRepository movementRepository;
    private final NotificationService notificationService;

    public InventoryService(InventoryIngredientRepository ingredientRepository,
                            InventoryMovementRepository movementRepository,
                            NotificationService notificationService) {
        this.ingredientRepository = ingredientRepository;
        this.movementRepository = movementRepository;
        this.notificationService = notificationService;
    }

    public List<InventoryIngredient> findAllIngredients() {
        return ingredientRepository.findAll();
    }

    public InventoryIngredient createIngredient(String name,
                                                String unit,
                                                BigDecimal stock,
                                                BigDecimal minStock) {
        InventoryIngredient ing = new InventoryIngredient();
        ing.setName(name);
        ing.setUnit(unit);
        ing.setStock(stock != null ? stock : BigDecimal.ZERO);
        ing.setMinStock(minStock != null ? minStock : BigDecimal.ZERO);
        return ingredientRepository.save(ing);
    }

    public InventoryIngredient getIngredient(Long id) {
        return ingredientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingredient not found: " + id));
    }

    public InventoryIngredient adjustStock(Long ingredientId,
                                           BigDecimal amount,
                                           String reason,
                                           Long orderId) {

        InventoryIngredient ing = getIngredient(ingredientId);

        BigDecimal newStock = ing.getStock().add(amount);
        if (newStock.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
        ing.setStock(newStock);
        InventoryIngredient saved = ingredientRepository.save(ing);

        InventoryMovement mov = new InventoryMovement();
        mov.setIngredient(saved);
        mov.setAmount(amount);
        mov.setReason(reason != null ? reason : "MANUAL");
        mov.setOrderId(orderId);
        movementRepository.save(mov);

        // если остаток стал меньше минимального – создаём уведомление для админа (условно)
        if (saved.getMinStock() != null
                && saved.getStock().compareTo(saved.getMinStock()) < 0) {
            notificationService.notifyLowStock(saved.getId(), saved.getName(), saved.getStock());
        }

        return saved;
    }

    public List<InventoryMovement> findAllMovements() {
        return movementRepository.findAll();
    }
}
