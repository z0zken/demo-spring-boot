package com.restapi.store.service;

import java.util.List;

import com.restapi.store.model.Product;

public interface IProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product productDetails);
    void deleteProduct(Long id);
    List<Product> searchProducts(String name);
    List<Product> getProductsByPriceRange(double minPrice, double maxPrice);
}
