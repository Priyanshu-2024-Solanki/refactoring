package org.example.bad;

public class NotificationSms {
    public void sendSms(String userId, String body) {
        System.out.println("Sending SMS to " + userId + ": " + body);
    }
}
