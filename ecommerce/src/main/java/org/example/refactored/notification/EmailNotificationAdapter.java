package org.example.refactored.notification;

import org.example.refactored.order.OrderNotificationContext;

public class EmailNotificationAdapter implements Notification {
    private final NotificationEmail notificationEmail;

    public EmailNotificationAdapter(NotificationEmail notificationEmail) {
        this.notificationEmail = notificationEmail;
    }

    @Override
    public void send(OrderNotificationContext context) {
        String body =
                "Hello " + context.getUserId() + ",\n\n" +
                        "Your order has been placed successfully.\n" +
                        "Product: " + context.getProductId() + "\n" +
                        "Quantity: " + context.getQty() + "\n" +
                        "Amount: ₹" + context.getAmount();

        notificationEmail.sendEmail(context.getUserId(), body);
    }
}
