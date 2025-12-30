package org.example.notifications;

public class PushNotification implements Notification{

    private String deviceToken;
    private String message;
    private String priority;

    private PushNotification() {}

    public static class Builder {
        private String deviceToken;
        private String message;
        private String priority;

        public Builder deviceToken(String dt) { this.deviceToken = dt; return this; }
        public Builder message(String m) { this.message = m; return this; }
        public Builder priority(String p) { this.priority = p; return this; }

        public PushNotification build() {
            PushNotification pushNotification = new PushNotification();
            pushNotification.deviceToken = this.deviceToken;
            pushNotification.message = this.message;
            pushNotification.priority = this.priority;
            return pushNotification;
        }
    }

    public void send() {
        System.out.println(
                "Sending PUSH to " + deviceToken +
                        " | Message: " + message +
                        " | Priority: " + priority
        );
    }
}
