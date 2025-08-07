package com.example.product_service.entity;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import lombok.Data;
@Data
@Entity
public class Product {
    @Id
    private String productId;
    private String name;
    private double price;
    private int stock;
    
	public Product(String productId, String name, double price, int stock) {
		this.productId = productId;
		this.name = name;
		this.price = price;
		this.stock = stock;
		
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}
	
}