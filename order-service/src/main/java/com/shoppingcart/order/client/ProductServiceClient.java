package com.shoppingcart.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

@FeignClient(name = "product-service", url = "http://localhost:8081")
public interface ProductServiceClient {

    @GetMapping("/api/products/{id}")
    Map<String, Object> getProduct(@PathVariable Long id);

    @PostMapping("/api/products/{id}/validate-inventory")
    Boolean validateInventory(@PathVariable Long id, @RequestParam Integer quantity);
}

