package org.example.notifications;

import org.example.abstractions.Notification;

/**
 * @overview Implémente une notification par console.
 */
public class ConsoleNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Sending notification via console : " + message);
    }
}
