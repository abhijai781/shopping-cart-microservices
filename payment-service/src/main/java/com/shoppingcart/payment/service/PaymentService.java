package com.shoppingcart.payment.service;

import com.shoppingcart.payment.model.Payment;
import com.shoppingcart.payment.model.PaymentStatus;
import com.shoppingcart.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.Random;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    private final Random random = new Random();

    public Payment initiatePayment(Payment payment) {
        payment.setStatus(PaymentStatus.PENDING);
        return paymentRepository.save(payment);
    }

    public Payment processPayment(Long paymentId) {
        Optional<Payment> payment = paymentRepository.findById(paymentId);
        if (payment.isPresent()) {
            Payment p = payment.get();
            p.setStatus(PaymentStatus.PROCESSING);
            paymentRepository.save(p);

            // Simulate payment processing - 90% success rate
            if (random.nextDouble() < 0.9) {
                p.setStatus(PaymentStatus.SUCCESS);
            } else {
                p.setStatus(PaymentStatus.FAILED);
            }
            return paymentRepository.save(p);
        }
        return null;
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public Payment getPaymentByOrderId(Long orderId) {
        return paymentRepository.findByOrderId(orderId);
    }

    public Payment refundPayment(Long paymentId) {
        Optional<Payment> payment = paymentRepository.findById(paymentId);
        if (payment.isPresent()) {
            Payment p = payment.get();
            if (p.getStatus() == PaymentStatus.SUCCESS) {
                p.setStatus(PaymentStatus.REFUNDED);
                return paymentRepository.save(p);
            }
        }
        return null;
    }
}

