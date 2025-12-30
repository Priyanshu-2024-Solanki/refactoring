package org.example.notifications.notificationFactory;

import org.example.notifications.Notification;
import org.example.notifications.NotificationRequest;

public abstract class NotificationFactory {

    public void sendNotification(NotificationRequest request) {
        Notification notification = createNotification(request);
        notification.send();
    }

    public abstract Notification createNotification(NotificationRequest request);
}
