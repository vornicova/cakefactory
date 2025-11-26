package com.example.cakefactory.inventory.controller;

import com.example.cakefactory.inventory.entity.InventoryIngredient;
import com.example.cakefactory.inventory.entity.InventoryMovement;
import com.example.cakefactory.inventory.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // список ингредиентов (для вкладки Inventory)
    @GetMapping("/ingredients")
    public List<InventoryIngredient> listIngredients() {
        return inventoryService.findAllIngredients();
    }

    // создание ингредиента
    @PostMapping("/ingredients")
    public InventoryIngredient createIngredient(@RequestBody CreateIngredientRequest request) {
        return inventoryService.createIngredient(
                request.getName(),
                request.getUnit(),
                request.getStock(),
                request.getMinStock()
        );
    }

    // изменение остатка
    @PostMapping("/ingredients/{id}/adjust")
    public InventoryIngredient adjustStock(@PathVariable Long id,
                                           @RequestBody AdjustStockRequest request) {
        return inventoryService.adjustStock(
                id,
                request.getAmount(),
                request.getReason(),
                request.getOrderId()
        );
    }

    // (опционально) список движений
    @GetMapping("/movements")
    public List<InventoryMovement> listMovements() {
        return inventoryService.findAllMovements();
    }
}
