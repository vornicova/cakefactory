package com.example.cakefactory.inventory.repository;

import com.example.cakefactory.inventory.entity.InventoryIngredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryIngredientRepository extends JpaRepository<InventoryIngredient, Long> {
}
