package org.example.notifications;

import org.example.notifications.notificationFactory.EmailFactory;
import org.example.notifications.notificationFactory.NotificationFactory;
import org.example.notifications.notificationFactory.NotificationFactorySelector;

public class Main {

    public static void main(String[] args) {

        String type = "EMAIL";
        String priority = "HIGH";

        NotificationRequest request = new NotificationRequest();
        request.setEmail("user@gmail.com");
        request.setSubject("Saying Hello");
        request.setBody("Nothing much , Just a causal Hi");
        request.setPriority("HIGH");

        NotificationFactory factory = NotificationFactorySelector.getFactory(type);
        factory.sendNotification(request);
    }
}
