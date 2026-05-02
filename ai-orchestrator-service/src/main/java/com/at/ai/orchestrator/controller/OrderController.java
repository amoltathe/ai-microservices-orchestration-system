package com.at.ai.orchestrator.controller;

import com.at.ai.orchestrator.model.OrchestrationResponse;
import com.at.ai.orchestrator.model.OrderRequest;
import com.at.ai.orchestrator.service.OrchestrationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrchestrationService service;

    public OrderController(OrchestrationService service) {
        this.service = service;
    }

    @PostMapping
    public OrchestrationResponse placeOrder(@RequestBody OrderRequest request) {
        return service.process(request);
    }
}