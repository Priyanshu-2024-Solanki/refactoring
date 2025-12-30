package org.example.unrefactored.notifications;

public class PushNotification {

    private String deviceToken;
    private String message;
    private String priority;

    public PushNotification(String deviceToken, String message, String priority) {
        this.deviceToken = deviceToken;
        this.message = message;
        this.priority = priority;
    }

    public void send() {
        System.out.println(
                "Sending PUSH to " + deviceToken +
                        " | Message: " + message +
                        " | Priority: " + priority
        );
    }
}
