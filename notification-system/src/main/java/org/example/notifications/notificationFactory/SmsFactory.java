package org.example.notifications.notificationFactory;

import org.example.notifications.Notification;
import org.example.notifications.NotificationRequest;
import org.example.notifications.SmsNotification;

public class SmsFactory extends NotificationFactory{
    @Override
    public Notification createNotification(NotificationRequest request) {
        return new SmsNotification.Builder()
                .phone(request.getPhone())
                .message(request.getMessage())
                .priority(request.getPriority())
                .build();
    }
}
