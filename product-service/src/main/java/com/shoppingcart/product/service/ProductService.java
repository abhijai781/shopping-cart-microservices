package com.shoppingcart.product.service;

import com.shoppingcart.product.model.Product;
import com.shoppingcart.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product product) {
        Optional<Product> existing = productRepository.findById(id);
        if (existing.isPresent()) {
            Product p = existing.get();
            p.setName(product.getName());
            p.setDescription(product.getDescription());
            p.setPrice(product.getPrice());
            p.setQuantity(product.getQuantity());
            return productRepository.save(p);
        }
        return null;
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    public boolean validateAndReduceInventory(Long productId, Integer quantity) {
        Optional<Product> product = productRepository.findById(productId);
        if (product.isPresent() && product.get().getQuantity() >= quantity) {
            Product p = product.get();
            p.setQuantity(p.getQuantity() - quantity);
            productRepository.save(p);
            return true;
        }
        return false;
    }
}

