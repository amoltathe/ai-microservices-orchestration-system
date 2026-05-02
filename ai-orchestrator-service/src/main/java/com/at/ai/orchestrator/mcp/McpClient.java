package com.at.ai.orchestrator.mcp;



import org.springframework.stereotype.Component;

@Component
public class McpClient {
/*
    private final InventoryTool inventoryTool;
    private final PaymentTool paymentTool;
    private final OrderTool orderTool;
    private final NotificationTool notificationTool;

    public McpClient(
            InventoryTool inventoryTool,
            PaymentTool paymentTool,
            OrderTool orderTool,
            NotificationTool notificationTool
    ) {
        this.inventoryTool = inventoryTool;
        this.paymentTool = paymentTool;
        this.orderTool = orderTool;
        this.notificationTool = notificationTool;
    }

    public void execute(String step, String request) {

        switch (step) {

            case "check_inventory" -> inventoryTool.execute(request);
            case "process_payment" -> paymentTool.execute(request);
            case "create_order" -> orderTool.execute(request);
            case "send_notification" -> notificationTool.execute(request);

            default -> throw new IllegalArgumentException("Unknown step: " + step);
        }
    }

 */
}