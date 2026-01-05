package org.example.refactored.order;

import org.example.refactored.InventoryManager;
import org.example.refactored.Logger;
import org.example.refactored.ReportGenerator;
import org.example.refactored.notification.Notification;
import org.example.refactored.payment.PaymentProcessor;
import org.example.refactored.pricing.PricingService;

public class OrderProcessingFacade {
    private final PaymentProcessor paymentProcessor;
    private final Notification notification;
    private final InventoryManager inventory;
    private final PricingService pricingService;
    private final ReportGenerator report;
    private final Logger logger;

    public OrderProcessingFacade(
            PaymentProcessor paymentProcessor,
            Notification notification,
            InventoryManager inventory,
            PricingService pricingService,
            ReportGenerator report,
            Logger logger
    ) {
        this.paymentProcessor = paymentProcessor;
        this.notification = notification;
        this.inventory = inventory;
        this.pricingService = pricingService;
        this.report = report;
        this.logger = logger;
    }

    public void processOrder(String userId, int productId, int qty) {
        logger.log("Start order for user " + userId);

        if(!inventory.isInStock(productId, qty)) {
            System.out.println("Out of stock");
            logger.log("Out of stock for product " + productId);
            return;
        }

        double finalAmount = pricingService.calculateFinalAmount(productId, qty, userId);

        // make payment through an adpater interface (proper - abstraction)
        paymentProcessor.makePayment(finalAmount);

        inventory.reserve(productId, qty);

        // ⭐ ONE call, ONE abstraction
        OrderNotificationContext context =
                new OrderNotificationContext(userId, productId, qty, finalAmount);

        notification.send(context);

        report.generateReport(userId, productId, qty, finalAmount);

        logger.log("Order completed for " + userId);
    }
}
