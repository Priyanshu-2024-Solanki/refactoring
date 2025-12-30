package org.example.unrefactored;

import org.example.notifications.EmailNotification;
import org.example.notifications.PushNotification;
import org.example.notifications.SmsNotification;

public class Main {

    public static void main(String[] args) {

        String type = "EMAIL";   // try SMS, PUSH later
        String priority = "HIGH";

        if (type.equals("EMAIL")) {
            EmailNotification email = new EmailNotification(
                    "user@gmail.com",
                    "Hello User",
                    "Welcome to our platform",
                    priority
            );
            email.send();
        }
        else if (type.equals("SMS")) {
            SmsNotification sms = new SmsNotification(
                    "9999999999",
                    "Your OTP is 1234",
                    priority
            );
            sms.send();
        }
        else if (type.equals("PUSH")) {
            PushNotification push = new PushNotification(
                    "device-token-abc",
                    "New Message Received",
                    priority
            );
            push.send();
        }
    }
}
