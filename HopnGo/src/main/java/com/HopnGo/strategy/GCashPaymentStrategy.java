package com.HopnGo.strategy;

import org.springframework.stereotype.Component;
import com.HopnGo.entity.PaymentEntity;

@Component
public class GCashPaymentStrategy implements PaymentStrategy {

    @Override
    public String getMethod() {
        return "GCASH";
    }

    @Override
    public void processPayment(PaymentEntity payment) {
        System.out.println("GCash payment selected.");
    }
}