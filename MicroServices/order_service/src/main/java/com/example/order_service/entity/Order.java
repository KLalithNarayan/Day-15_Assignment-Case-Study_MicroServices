package com.example.order_service.entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

public class Order {
	@Id
	@GeneratedValue
    private String orderId;
    private String productId;
    private int quantity;
    private double totalAmount;
    private String status;
	public Order() {}
	public Order(String orderId, String productId, int quantity, double totalAmount, String status) {
		super();
		this.orderId = orderId;
		this.productId = productId;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
		this.status = status;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	} 
    
}
