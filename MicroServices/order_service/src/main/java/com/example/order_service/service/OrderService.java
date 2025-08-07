package com.example.order_service.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.order_service.client.PaymentClient;
import com.example.order_service.client.ProductClient;
import com.example.order_service.dto.PaymentRequest;
import com.example.order_service.dto.PaymentResponse;
import com.example.order_service.dto.ProductResponse;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;
@Service
public class OrderService {
	    @Autowired
	    private OrderRepository orderRepo;

	    @Autowired
	    private ProductClient productClient;

	    @Autowired
	    private PaymentClient paymentClient;

	    public Order placeOrder(String productId, int quantity) {
	        ProductResponse product = productClient.getProductById(productId);

	        if (product.getStock() < quantity) {
	            throw new RuntimeException("Insufficient stock");
	        }

	        // 2. Calculate total
	        double total = product.getPrice() * quantity;
	        String orderId = UUID.randomUUID().toString();

	        // 3. Create order with pending payment
	        Order order = new Order();
	        order.setOrderId(orderId);
	        order.setProductId(productId);
	        order.setQuantity(quantity);
	        order.setTotalAmount(total);
	        order.setStatus("PENDING_PAYMENT");
	        orderRepo.save(order);

	        // 4. Make payment
	        PaymentRequest paymentRequest = new PaymentRequest();
	        paymentRequest.setOrderId(orderId);
	        paymentRequest.setAmount(total);
	        paymentRequest.setPaymentMethod("Credit Card");

	        PaymentResponse paymentResponse = paymentClient.makePayment(paymentRequest);

	        // 5. Update status and reduce stock
	        if ("SUCCESS".equalsIgnoreCase(paymentResponse.getStatus())) {
	            order.setStatus("CONFIRMED");
	            productClient.reduceStock(productId, quantity);
	        } else {
	            order.setStatus("FAILED");
	        }

	        return orderRepo.save(order);
	    }
}