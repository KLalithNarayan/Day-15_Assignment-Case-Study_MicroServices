package com.example.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(name = "product-service")
public interface ProductClient {
	@GetMapping("/products/{id}")
    ProductResponse getProductById(@PathVariable("id") String productId);

    @PutMapping("/products/{id}/reduceStock")
    void reduceStock(@PathVariable("id") String id, @RequestParam int qty);
}

class ProductResponse {
    public String name;
    public double price;
    public int stock;
}
