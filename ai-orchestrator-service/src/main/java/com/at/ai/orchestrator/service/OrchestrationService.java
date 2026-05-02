package com.at.ai.orchestrator.service;



import com.at.ai.orchestrator.config.OrchestratorProperties;
import com.at.ai.orchestrator.mcp.InventoryTool;
import com.at.ai.orchestrator.mcp.NotificationTool;
import com.at.ai.orchestrator.mcp.OrderTool;
import com.at.ai.orchestrator.mcp.PaymentTool;
import com.at.ai.orchestrator.model.OrchestrationResponse;
import com.at.ai.orchestrator.model.OrderRequest;
import com.at.ai.orchestrator.model.RequestMapper;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@Service
public class OrchestrationService {

        private final OrchestratorProperties properties;
        private final LlmPlannerService planner;
        private final InventoryTool inventory;
        private final PaymentTool payment;
        private final OrderTool order;
        private final NotificationTool notification;
        /**
         * STEP HANDLERS REGISTRY (MCP-style execution map)
         */
        private final Map<String, Consumer<OrderRequest>> handlers;
        public OrchestrationService(
                OrchestratorProperties properties,
                LlmPlannerService planner,
                InventoryTool inventory,
                PaymentTool payment,
                OrderTool order,
                NotificationTool notification
        ) {
            this.properties = properties;
            this.planner = planner;
            this.inventory = inventory;
            this.payment = payment;
            this.order = order;
            this.notification = notification;
            this.handlers = Map.of(
                    "check_inventory", this::handleInventory,
                    "process_payment", this::handlePayment,
                    "create_order", this::handleOrder,
                    "send_notification", this::handleNotification
            );
        }

    public OrchestrationResponse process(OrderRequest request) {
        List<String> allowedSteps = properties.getSteps().getAllowed();

        String traceId = MDC.get("traceId");
        List<String> steps = planner.createPlan(request);
        List<String> executedSteps = new ArrayList<>();

        for (String step : steps) {

            // 🔐 CONFIG GUARD (LLM safety layer)
            if (!allowedSteps.contains(step)) {
                throw new IllegalArgumentException(
                        "Blocked step from LLM: " + step
                );
            }

            Consumer<OrderRequest> handler = handlers.get(step);

            if (handler == null) {
                throw new IllegalArgumentException(
                        "Invalid step from LLM: " + step
                );
            }

            handler.accept(request);
            executedSteps.add(step);
        }

        return new OrchestrationResponse(
                "SUCCESS",
                "Order processed successfully",
                executedSteps,
                traceId,
                Instant.now()
        );

        //return "ORDER COMPLETED";
    }
    // =========================
    // STEP HANDLERS
    // =========================

    private void handleInventory(OrderRequest request) {
        inventory.checkInventory(
                RequestMapper.toInventory(request)
        );
        log("Inventory checked");
    }

    private void handlePayment(OrderRequest request) {
        payment.processPayment(
                RequestMapper.toPayment(request)
        );
        log("Payment processed");
    }

    private void handleOrder(OrderRequest request) {
        order.createOrder(
                RequestMapper.toOrder(request)
        );
        log("Order created");
    }

    private void handleNotification(OrderRequest request) {
        notification.sendNotification(
                RequestMapper.toNotification(request)
        );
        log("Notification sent");
    }

    // =========================
    // LOGGER
    // =========================

    private void log(String message) {
        System.out.println("[ORCHESTRATOR] " + message);
    }
}