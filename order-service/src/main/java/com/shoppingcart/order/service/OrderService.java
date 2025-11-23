package com.shoppingcart.order.service;

import com.shoppingcart.order.model.Order;
import com.shoppingcart.order.model.OrderItem;
import com.shoppingcart.order.model.OrderStatus;
import com.shoppingcart.order.repository.OrderRepository;
import com.shoppingcart.order.client.ProductServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductServiceClient productServiceClient;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<Order> getOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public Order createOrder(Order order) {
        order.setStatus(OrderStatus.PENDING);
        return orderRepository.save(order);
    }

    public Order updateOrderStatus(Long id, OrderStatus status) {
        Optional<Order> order = orderRepository.findById(id);
        if (order.isPresent()) {
            Order o = order.get();
            o.setStatus(status);
            return orderRepository.save(o);
        }
        return null;
    }

    public boolean validateOrderItems(Order order) {
        for (OrderItem item : order.getItems()) {
            try {
                Boolean valid = productServiceClient.validateInventory(item.getProductId(), item.getQuantity());
                if (!valid) {
                    return false;
                }
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }
}

