package com.example.cakefactory.catalog.service;

import com.example.cakefactory.catalog.entity.Product;
import com.example.cakefactory.catalog.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    public Product create(Product product) {
        product.setId(null); // на всякий случай
        return productRepository.save(product);
    }

    public Product update(Long id, Product updated) {
        Product existing = getById(id);
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setBasePrice(updated.getBasePrice());
        existing.setImageUrl(updated.getImageUrl());
        existing.setActive(updated.isActive());
        return productRepository.save(existing);
    }

    /** Удалить один продукт */
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    /** Удалить все продукты */
    public void deleteAll() {
        productRepository.deleteAll();
    }
}
