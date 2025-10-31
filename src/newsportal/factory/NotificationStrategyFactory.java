package newsportal.factory;

import newsportal.strategy.*;

public final class NotificationStrategyFactory {

    private NotificationStrategyFactory() {}
    public static NotificationStrategy create(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Notification type cannot be null");
        }
        switch (type.trim().toLowerCase()) {
            case "email": return new EmailNotification();
            case "sms":   return new SmsNotification();
            case "push":  return new PushNotification();
            default: throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}