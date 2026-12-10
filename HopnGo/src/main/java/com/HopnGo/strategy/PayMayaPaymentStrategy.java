package com.HopnGo.strategy;

import com.HopnGo.entity.PaymentEntity;

import org.springframework.stereotype.Component;

@Component
public class PayMayaPaymentStrategy implements PaymentStrategy {

    @Override
    public String getMethod() {
        return "PAYMAYA";
    }

    @Override
    public void processPayment(PaymentEntity payment) {

        System.out.println("Processing payment through PAYMAYA...");
        
    }
}