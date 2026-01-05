package org.example.refactored.notification;

import org.example.refactored.order.OrderNotificationContext;

import java.util.List;

public class GroupNotification implements Notification{
    private final List<Notification> notifications;

    public GroupNotification(List<Notification> notification) {
        this.notifications = notification;
    }

    @Override
    public void send(OrderNotificationContext context) {
        for(Notification notification : notifications) {
            notification.send(context);
        }
    }
}
