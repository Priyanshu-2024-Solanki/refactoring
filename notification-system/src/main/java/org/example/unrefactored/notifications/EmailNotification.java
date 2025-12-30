package org.example.unrefactored.notifications;

public class EmailNotification {

    private String email;
    private String subject;
    private String body;
    private String priority;

    public EmailNotification(String email, String subject, String body, String priority) {
        this.email = email;
        this.subject = subject;
        this.body = body;
        this.priority = priority;
    }

    public void send() {
        System.out.println(
                "Sending EMAIL to " + email +
                        " | Subject: " + subject +
                        " | Priority: " + priority
        );
    }
}
