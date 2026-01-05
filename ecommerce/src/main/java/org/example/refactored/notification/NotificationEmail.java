package org.example.refactored.notification;

public class NotificationEmail {
    public void sendEmail(String userId, String body) {
        System.out.println("Sending EMAIL to " + userId + ": " + body);
    }
}
