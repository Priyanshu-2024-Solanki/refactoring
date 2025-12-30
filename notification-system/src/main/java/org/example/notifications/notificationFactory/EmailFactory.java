package org.example.notifications.notificationFactory;

import org.example.notifications.EmailNotification;
import org.example.notifications.Notification;
import org.example.notifications.NotificationRequest;

public class EmailFactory extends NotificationFactory{
    @Override
    public Notification createNotification(NotificationRequest request) {
        return new EmailNotification.Builder().email(request.getEmail())
                .body(request.getBody())
                .subject(request.getSubject())
                .priority(request.getPriority())
                .build();
    }
}
