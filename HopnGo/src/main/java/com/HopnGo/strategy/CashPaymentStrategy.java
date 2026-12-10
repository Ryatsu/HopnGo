package com.HopnGo.strategy;

import org.springframework.stereotype.Component;

import com.HopnGo.entity.PaymentEntity;

@Component
public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public String getMethod() {
        return "CASH";
    }

    @Override
    public void processPayment(PaymentEntity payment) {

        System.out.println("Cash payment selected.");
    }
}