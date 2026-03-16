package org.example.notifications;

import org.example.abstractions.Notification;

/**
 * @overview Implémente une notification par SMS.
 */
public class SmsNotification implements Notification {

    private final String phoneNumber;

    public SmsNotification(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send(String message) {
        System.out.println("Sending notification to " + getPhoneNumber() + " via SMS : " + message);
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
