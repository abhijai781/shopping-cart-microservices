package com.shoppingcart.orchestrator.model;

public enum SagaStatus {
    PENDING,
    ORDER_CREATED,
    PAYMENT_INITIATED,
    PAYMENT_SUCCESS,
    COMPLETED,
    FAILED,
    COMPENSATING,
    COMPENSATED
}

