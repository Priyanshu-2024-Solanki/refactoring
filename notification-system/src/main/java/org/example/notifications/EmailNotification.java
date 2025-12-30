package org.example.notifications;

public class EmailNotification implements Notification {

    private String email;
    private String subject;
    private String body;
    private String priority;

    private EmailNotification() {};

    public static class Builder {
        private String email;
        private String subject;
        private String body;
        private String priority;

        public Builder email(String email) { this.email = email; return this;}
        public Builder subject(String subject) { this.subject = subject; return this;}
        public Builder body(String body) { this.body = body; return this;}
        public Builder priority(String priority) { this.priority = priority; return this;}

        public EmailNotification build() {
            EmailNotification notification = new EmailNotification();
            notification.email = this.email;
            notification.subject = this.subject;
            notification.body = this.body;
            notification.priority = this.priority;
            return notification;
        }
    }

    public void send() {
        System.out.println(
                "Sending EMAIL to " + email +
                        " | Subject: " + subject +
                        " | Priority: " + priority
        );
    }
}
