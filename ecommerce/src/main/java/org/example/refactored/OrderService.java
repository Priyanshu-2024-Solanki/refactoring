package org.example.refactored;

import org.example.refactored.order.OrderProcessingFacade;

public class OrderService {
    private final OrderProcessingFacade order;

    public OrderService(OrderProcessingFacade order) {
        this.order = order;
    }

    public void placeOrder(String userId, int productId, int qty) {
        order.processOrder(userId, productId, qty);
    }
}
