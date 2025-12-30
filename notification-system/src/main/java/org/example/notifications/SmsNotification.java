package org.example.notifications;

public class SmsNotification implements Notification{

    private String phone;
    private String message;
    private String priority;

    private SmsNotification() {}

    public static class Builder {
        private String phone;
        private String message;
        private String priority;
        public Builder phone(String p) { this.phone = p; return this; }
        public Builder message(String m) { this.message = m; return this; }
        public Builder priority(String p) { this.priority = p; return this; }

        public SmsNotification build() {
            SmsNotification smsNotification = new SmsNotification();
            smsNotification.phone = this.phone;
            smsNotification.message = this.message;
            smsNotification.priority = this.priority;
            return smsNotification;
        }
    }

    public void send() {
        System.out.println(
                "Sending SMS to " + phone +
                        " | Message: " + message +
                        " | Priority: " + priority
        );
    }
}

