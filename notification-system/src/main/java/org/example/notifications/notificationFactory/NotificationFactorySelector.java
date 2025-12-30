package org.example.notifications.notificationFactory;

public class NotificationFactorySelector {

    public static NotificationFactory getFactory(String type) {
        switch (type) {
            case "Email" :
                return new EmailFactory();
            case "Push" :
                return new PushFactory();
            case "Sms" :
                return new SmsFactory();
            default:
                throw new IllegalArgumentException("Unsupported Type");
        }
    }
}
