package com.HopnGo.strategy;

import org.springframework.stereotype.Component;

import com.HopnGo.entity.PaymentEntity;

@Component
public class CardPaymentStrategy implements PaymentStrategy {

    @Override
    public String getMethod() {
        return "CARD";
    }

    @Override
    public void processPayment(PaymentEntity payment) {

        System.out.println("Card payment selected.");
    }
}