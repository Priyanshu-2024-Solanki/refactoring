package org.example.unrefactored.notifications;

public class SmsNotification {

    private String phone;
    private String message;
    private String priority;

    public SmsNotification(String phone, String message, String priority) {
        this.phone = phone;
        this.message = message;
        this.priority = priority;
    }

    public void send() {
        System.out.println(
                "Sending SMS to " + phone +
                        " | Message: " + message +
                        " | Priority: " + priority
        );
    }
}

