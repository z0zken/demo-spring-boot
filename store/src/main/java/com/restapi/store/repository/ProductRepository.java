package com.restapi.store.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restapi.store.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // This interface will automatically have methods for CRUD operations
    // such as save, findById, findAll, deleteById, etc.
}
