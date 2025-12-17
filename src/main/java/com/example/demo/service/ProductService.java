package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;
    
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public Optional<Product> getProductById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return Optional.empty();
        }
        return productRepository.findById(id);
    }
    
    public Product createProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        
        if (product.getPrice() == null) {
            throw new IllegalArgumentException("Product price must not be null");
        }
        
        if (product.getPrice() < 0.0) {
            throw new IllegalArgumentException("Product price must be non-negative");
        }
        
        if (product.getStock() == null) {
            throw new IllegalArgumentException("Product stock must not be null");
        }
        
        if (product.getStock() < 0) {
            throw new IllegalArgumentException("Product stock must be non-negative");
        }
        
        return productRepository.save(product);
    }
}
