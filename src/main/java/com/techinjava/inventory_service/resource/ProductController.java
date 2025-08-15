package com.techinjava.inventory_service.resource;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.techinjava.inventory_service.entity.Product;
import com.techinjava.inventory_service.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    

    private ProductService productService;

    ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> fetchProducts() {
        return productService.getProducts();
    }

    @GetMapping("/{category}")
    public List<Product> fetchProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }
}
