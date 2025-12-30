package org.example.notifications.notificationFactory;

import org.example.notifications.Notification;
import org.example.notifications.NotificationRequest;
import org.example.notifications.PushNotification;

public class PushFactory extends NotificationFactory{
    @Override
    public Notification createNotification(NotificationRequest request) {
        return new PushNotification.Builder()
                .message(request.getMessage())
                .deviceToken(request.getDeviceToken())
                .priority(request.getPriority())
                .build();
    }
}
