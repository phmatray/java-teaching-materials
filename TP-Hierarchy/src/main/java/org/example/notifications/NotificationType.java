package org.example.notifications;

import org.example.abstractions.Notification;

public enum NotificationType {
    CONSOLE_NOTIFICATION,
    EMAIL_NOTIFICATION,
    SMS_NOTIFICATION;

    public Notification getNotification() {
        return switch (this) {
            case CONSOLE_NOTIFICATION -> new ConsoleNotification();
            case EMAIL_NOTIFICATION -> new EmailNotification("john.doe@example.com", "Notification");
            case SMS_NOTIFICATION -> new SmsNotification("+1234567890");
        };
    }
}
