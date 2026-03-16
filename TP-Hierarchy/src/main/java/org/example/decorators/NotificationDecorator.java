package org.example.decorators;

import org.example.abstractions.Notification;

/**
 * @overview Étend dynamiquement les fonctionnalités d'une notification.
 */
public abstract class NotificationDecorator implements Notification {

    protected Notification notification;

    public NotificationDecorator(Notification notification) {
        this.notification = notification;
    }

    @Override
    public void send(String message) {
        notification.send(message);
    }
}
