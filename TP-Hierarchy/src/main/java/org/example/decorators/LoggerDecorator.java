package org.example.decorators;

import org.example.abstractions.Logger;
import org.example.abstractions.Notification;

public class LoggerDecorator extends NotificationDecorator {

    private final Logger logger;

    public LoggerDecorator(Notification notification, Logger logger) {
        super(notification);
        this.logger = logger;
    }

    @Override
    public void send(String message) {
        System.out.println("Logging message...");
        logger.log(message);
        super.send(message);
    }
}
