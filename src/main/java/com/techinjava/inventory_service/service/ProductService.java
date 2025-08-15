package com.techinjava.inventory_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.techinjava.inventory_service.entity.Product;
import com.techinjava.inventory_service.repository.ProductRepository;

@Service
public class ProductService {
    
    private ProductRepository productRepository;

    ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
}
