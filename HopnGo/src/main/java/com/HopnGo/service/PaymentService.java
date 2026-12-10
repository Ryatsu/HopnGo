package com.HopnGo.service;

import com.HopnGo.entity.PaymentEntity;
import com.HopnGo.entity.RideEntity;
import com.HopnGo.repository.PaymentRepository;
import com.HopnGo.repository.RideRepository;
import com.HopnGo.strategy.PaymentStrategy;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RideRepository rideRepository;
    private final Map<String, PaymentStrategy> paymentStrategies;

    public PaymentService(
            PaymentRepository paymentRepository,
            RideRepository rideRepository,
            List<PaymentStrategy> strategies) {

        this.paymentRepository = paymentRepository;
        this.rideRepository = rideRepository;

        this.paymentStrategies = strategies.stream()
                .collect(Collectors.toMap(
                        strategy -> strategy.getMethod().toUpperCase(),
                        Function.identity()
                ));
    }

    public PaymentEntity processPayment(Long rideId, String method) {

        RideEntity ride = rideRepository.findById(rideId)
                .orElseThrow(() ->
                        new RuntimeException("Ride not found"));

        if (!RideEntity.COMPLETED.equals(ride.getStatus())) {
            throw new IllegalStateException(
                    "Ride must be completed before payment"
            );
        }

        if (ride.getFare() == null ||
                ride.getFare().signum() <= 0) {
            throw new IllegalArgumentException("Invalid ride fare");
        }

        if (ride.getPayment() != null) {
            throw new IllegalStateException(
                    "Payment already exists for this ride"
            );
        }

        if (method == null || method.isBlank()) {
            throw new IllegalArgumentException(
                    "Payment method is required"
            );
        }

        String selectedMethod = method.trim().toUpperCase();

        PaymentStrategy strategy = paymentStrategies.get(selectedMethod);

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Unsupported payment method: " + selectedMethod
            );
        }

        PaymentEntity payment = new PaymentEntity(
                ride.getFare(),
                selectedMethod,
                PaymentEntity.PENDING
        );

        strategy.processPayment(payment);

        PaymentEntity savedPayment = paymentRepository.save(payment);

        ride.setPayment(savedPayment);
        rideRepository.save(ride);

        return savedPayment;
    }

    public PaymentEntity confirmPayment(Long paymentId) {

        PaymentEntity payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));

        payment.markAsPaid();

        return paymentRepository.save(payment);
    }

    public PaymentEntity refundPayment(Long paymentId) {

        PaymentEntity payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new RuntimeException("Payment not found"));

        payment.markAsRefunded();

        return paymentRepository.save(payment);
    }

    // View all payment records
    @Transactional(readOnly = true)
    public List<PaymentEntity> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Payment history for a specific passenger
    @Transactional(readOnly = true)
    public List<PaymentEntity> getPaymentsByPassenger(Long passengerId) {

        return rideRepository.findByPassenger_UserId(passengerId)
                .stream()
                .map(RideEntity::getPayment)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
}