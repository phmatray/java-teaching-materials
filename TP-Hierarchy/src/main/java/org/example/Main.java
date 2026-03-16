package org.example;

import org.example.abstractions.EncryptionStrategy;
import org.example.abstractions.Logger;
import org.example.abstractions.Notification;
import org.example.decorators.EncryptionDecorator;
import org.example.decorators.LoggerDecorator;
import org.example.encryptions.EncryptionType;
import org.example.loggers.LoggerType;
import org.example.notifications.NotificationType;

public class Main {
    public static void main(String[] args) {
        System.out.println("Notificator");
        System.out.println("-----------");

        // Get notification
        Notification notification = createDefaultNotification();

        // Send notifications
        notification.send("Hello, world!");
    }

    private static Notification createDefaultNotification() {
        return createNotification(
                NotificationType.SMS_NOTIFICATION,
                EncryptionType.AES_ENCRYPTION,
                LoggerType.FILE_LOGGER);
    }

    private static Notification createNotification(
            NotificationType notificationType,
            EncryptionType encryptionType,
            LoggerType loggerType
    ) {
        // Create notification
        Notification notification = notificationType.getNotification();

        // Decorate notification with encryption
        EncryptionStrategy encryptionStrategy = encryptionType.getEncryptionStrategy();
        notification = new EncryptionDecorator(notification, encryptionStrategy);

        // Decorate notification with logger
        Logger logger = loggerType.getLogger();
        notification = new LoggerDecorator(notification, logger);

        return notification;
    }
}
