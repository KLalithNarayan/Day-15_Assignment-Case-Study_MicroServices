package com.example.paymentservice.service;

import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.paymentservice.entity.Payment;
import com.example.paymentservice.repository.PaymentRepository;

@Service
public class PaymentService {
	@Autowired
    private PaymentRepository repo;

    public Payment makePayment(Payment payment) {
        
        payment.setStatus(new Random().nextBoolean() ? "SUCCESS" : "FAILED");
        return repo.save(payment);
    }
}

