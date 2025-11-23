package com.shoppingcart.orchestrator.repository;

import com.shoppingcart.orchestrator.model.SagaTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SagaTransactionRepository extends JpaRepository<SagaTransaction, Long> {
    SagaTransaction findByOrderId(Long orderId);
}

