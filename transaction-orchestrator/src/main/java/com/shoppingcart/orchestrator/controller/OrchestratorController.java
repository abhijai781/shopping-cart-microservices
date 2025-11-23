package com.shoppingcart.orchestrator.controller;

import com.shoppingcart.orchestrator.model.SagaTransaction;
import com.shoppingcart.orchestrator.service.SagaOrchestrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/orchestrator")
@CrossOrigin(origins = "*")
public class OrchestratorController {

    @Autowired
    private SagaOrchestrationService orchestrationService;

    @PostMapping("/saga/execute")
    public ResponseEntity<SagaTransaction> executeSaga(
            @RequestParam Long orderId,
            @RequestParam Double amount,
            @RequestParam String paymentMethod) {
        SagaTransaction saga = orchestrationService.orchestrateTransaction(orderId, amount, paymentMethod);
        return ResponseEntity.status(HttpStatus.CREATED).body(saga);
    }

    @GetMapping("/saga/{sagaId}")
    public ResponseEntity<SagaTransaction> getSaga(@PathVariable Long sagaId) {
        Optional<SagaTransaction> saga = orchestrationService.getSagaById(sagaId);
        return saga.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/saga/order/{orderId}")
    public ResponseEntity<SagaTransaction> getSagaByOrderId(@PathVariable Long orderId) {
        Optional<SagaTransaction> saga = orchestrationService.getSagaByOrderId(orderId);
        return saga.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}

