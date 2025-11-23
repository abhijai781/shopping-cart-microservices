package com.shoppingcart.orchestrator.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@FeignClient(name = "order-service", url = "http://localhost:8082")
public interface OrderServiceClient {

    @GetMapping("/api/orders/{id}")
    Map<String, Object> getOrder(@PathVariable Long id);

    @PutMapping("/api/orders/{id}/status")
    Map<String, Object> updateOrderStatus(@PathVariable Long id, @RequestParam String status);
}

