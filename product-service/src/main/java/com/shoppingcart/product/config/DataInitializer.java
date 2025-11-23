package com.shoppingcart.product.config;

import com.shoppingcart.product.model.Product;
import com.shoppingcart.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Autowired
    private ProductRepository productRepository;

    @Bean
    public ApplicationRunner initializeData() {
        return args -> {
            // Check if data already exists
            if (productRepository.count() == 0) {
                productRepository.save(new Product("Laptop", "High-performance laptop with 16GB RAM", 999.99, 10));
                productRepository.save(new Product("Mouse", "Wireless gaming mouse", 49.99, 50));
                productRepository.save(new Product("Keyboard", "Mechanical keyboard with RGB lighting", 149.99, 25));
                productRepository.save(new Product("Monitor", "4K Ultra HD 27-inch monitor", 349.99, 15));
                productRepository.save(new Product("Headphones", "Noise-cancelling Bluetooth headphones", 199.99, 30));
                productRepository.save(new Product("USB-C Cable", "Fast charging USB-C cable 2-pack", 19.99, 100));
                productRepository.save(new Product("Webcam", "1080p HD webcam with microphone", 79.99, 20));
                productRepository.save(new Product("Monitor Stand", "Adjustable monitor stand", 59.99, 18));
            }
        };
    }
}

