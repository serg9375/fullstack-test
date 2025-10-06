package com.example.productapp;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repository interface for Product entity persistence operations.
 * Provides CRUD operations through Spring Data JPA.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}
