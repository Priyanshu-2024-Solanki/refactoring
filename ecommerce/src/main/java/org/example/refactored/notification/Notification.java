package org.example.refactored.notification;

import org.example.refactored.order.OrderNotificationContext;

public interface Notification {
    void send(OrderNotificationContext context);
}