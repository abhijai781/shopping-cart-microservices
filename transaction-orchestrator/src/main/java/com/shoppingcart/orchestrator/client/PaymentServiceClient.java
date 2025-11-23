package com.shoppingcart.orchestrator.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "payment-service", url = "http://localhost:8083")
public interface PaymentServiceClient {

    @PostMapping("/api/payments")
    Map<String, Object> initiatePayment(@RequestBody Map<String, Object> payment);

    @PostMapping("/api/payments/{id}/process")
    Map<String, Object> processPayment(@PathVariable Long id);

    @PostMapping("/api/payments/{id}/refund")
    Map<String, Object> refundPayment(@PathVariable Long id);

    @GetMapping("/api/payments/{id}")
    Map<String, Object> getPayment(@PathVariable Long id);
}

