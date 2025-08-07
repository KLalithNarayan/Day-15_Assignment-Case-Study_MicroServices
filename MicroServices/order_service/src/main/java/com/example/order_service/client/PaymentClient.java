package com.example.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
@FeignClient(name = "payment-service")
public interface PaymentClient {
	@PostMapping("/payments")
    PaymentResponse makePayment(@RequestBody PaymentRequest request);
}

class PaymentRequest {
    public String orderId;
    public double amount;
    public String paymentMethod = "Credit Card";
}

class PaymentResponse {
    public String status; // SUCCESS / FAILED
}


