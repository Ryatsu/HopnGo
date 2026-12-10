package com.HopnGo.strategy;

import com.HopnGo.entity.PaymentEntity;

public interface PaymentStrategy {

    String getMethod();

    void processPayment(PaymentEntity payment);
}