package com.shoppingcart.orchestrator.service;

import com.shoppingcart.orchestrator.model.SagaTransaction;
import com.shoppingcart.orchestrator.model.SagaStatus;
import com.shoppingcart.orchestrator.repository.SagaTransactionRepository;
import com.shoppingcart.orchestrator.client.OrderServiceClient;
import com.shoppingcart.orchestrator.client.PaymentServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class SagaOrchestrationService {

    @Autowired
    private SagaTransactionRepository sagaRepository;

    @Autowired
    private OrderServiceClient orderServiceClient;

    @Autowired
    private PaymentServiceClient paymentServiceClient;

    /**
     * Orchestrates the Saga for Order + Payment
     * Step 1: Create/Confirm Order
     * Step 2: Initiate Payment
     * Step 3: Process Payment
     * If any step fails, compensate (rollback)
     */
    public SagaTransaction orchestrateTransaction(Long orderId, Double amount, String paymentMethod) {
        SagaTransaction saga = new SagaTransaction();
        saga.setOrderId(orderId);
        saga.setStatus(SagaStatus.PENDING);
        saga = sagaRepository.save(saga);

        try {
            // Step 1: Update Order Status to CONFIRMED
            saga.setStatus(SagaStatus.ORDER_CREATED);
            saga = sagaRepository.save(saga);

            // Step 2: Initiate Payment
            Map<String, Object> paymentRequest = new HashMap<>();
            paymentRequest.put("orderId", orderId);
            paymentRequest.put("amount", amount);
            paymentRequest.put("paymentMethod", paymentMethod);
            paymentRequest.put("status", "PENDING");

            Map<String, Object> paymentResponse = paymentServiceClient.initiatePayment(paymentRequest);
            Long paymentId = ((Number) paymentResponse.get("id")).longValue();
            saga.setPaymentId(paymentId);
            saga.setStatus(SagaStatus.PAYMENT_INITIATED);
            saga = sagaRepository.save(saga);

            // Step 3: Process Payment
            Map<String, Object> processResponse = paymentServiceClient.processPayment(paymentId);
            String paymentStatus = (String) processResponse.get("status");

            if ("SUCCESS".equals(paymentStatus)) {
                saga.setStatus(SagaStatus.PAYMENT_SUCCESS);
                saga = sagaRepository.save(saga);

                // Update Order Status to PAID
                orderServiceClient.updateOrderStatus(orderId, "PAID");

                saga.setStatus(SagaStatus.COMPLETED);
                saga = sagaRepository.save(saga);
            } else {
                // Payment Failed - Compensate
                saga.setStatus(SagaStatus.FAILED);
                saga.setFailureReason("Payment processing failed");
                saga = sagaRepository.save(saga);

                compensate(saga);
            }
        } catch (Exception e) {
            saga.setStatus(SagaStatus.FAILED);
            saga.setFailureReason(e.getMessage());
            saga = sagaRepository.save(saga);

            compensate(saga);
        }

        return saga;
    }

    /**
     * Compensate (rollback) the transaction
     */
    private void compensate(SagaTransaction saga) {
        try {
            saga.setStatus(SagaStatus.COMPENSATING);
            sagaRepository.save(saga);

            // Refund Payment if exists
            if (saga.getPaymentId() != null) {
                try {
                    paymentServiceClient.refundPayment(saga.getPaymentId());
                } catch (Exception e) {
                    System.err.println("Failed to refund payment: " + e.getMessage());
                }
            }

            // Update Order Status to CANCELLED
            try {
                orderServiceClient.updateOrderStatus(saga.getOrderId(), "CANCELLED");
            } catch (Exception e) {
                System.err.println("Failed to cancel order: " + e.getMessage());
            }

            saga.setStatus(SagaStatus.COMPENSATED);
            sagaRepository.save(saga);
        } catch (Exception e) {
            System.err.println("Compensation failed: " + e.getMessage());
        }
    }

    public Optional<SagaTransaction> getSagaByOrderId(Long orderId) {
        return Optional.ofNullable(sagaRepository.findByOrderId(orderId));
    }

    public Optional<SagaTransaction> getSagaById(Long sagaId) {
        return sagaRepository.findById(sagaId);
    }
}

