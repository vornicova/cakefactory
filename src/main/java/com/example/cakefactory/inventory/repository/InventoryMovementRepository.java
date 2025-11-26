package com.example.cakefactory.inventory.repository;

import com.example.cakefactory.inventory.entity.InventoryMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InventoryMovementRepository extends JpaRepository<InventoryMovement, Long> {

    List<InventoryMovement> findByIngredientId(Long ingredientId);
}
