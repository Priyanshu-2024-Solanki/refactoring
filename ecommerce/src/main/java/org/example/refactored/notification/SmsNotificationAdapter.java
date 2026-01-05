package org.example.refactored.notification;

import org.example.refactored.order.OrderNotificationContext;

public class SmsNotificationAdapter implements Notification {
    private final NotificationSms notificationSms;

    public SmsNotificationAdapter(NotificationSms notificationSms) {
        this.notificationSms = notificationSms;
    }

    @Override
    public void send(OrderNotificationContext context) {
        String body =
                "Order placed! Product " +
                        context.getProductId() +
                        ", Amt ₹" + context.getAmount();

        notificationSms.sendSms(context.getUserId(), body);
    }
}
