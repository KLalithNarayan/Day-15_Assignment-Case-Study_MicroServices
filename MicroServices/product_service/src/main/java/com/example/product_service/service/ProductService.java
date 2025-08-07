package com.example.product_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.product_service.entity.Product;
import com.example.product_service.repository.ProductRepository;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public Product addProduct(Product product) {
        return repo.save(product);
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public Product getProductById(String productId) {
        return repo.findById(productId).orElse(null);
    }

    public void reduceStock(String productId, int qty) {
        Product product = repo.findById(productId).orElseThrow();
        product.setStock(product.getStock() - qty);
        repo.save(product);
    }
}