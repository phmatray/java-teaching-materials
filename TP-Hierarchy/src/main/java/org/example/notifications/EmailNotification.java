package org.example.notifications;

import org.example.abstractions.Notification;

/**
 * @overview Implémente une notification par email.
 */
public class EmailNotification implements Notification {

    private final String email;
    private final String subject;

    public EmailNotification(String email, String subject) {
        this.email = email;
        this.subject = subject;
    }

    @Override
    public void send(String message) {
        String builder =
                "Sending notification via email : " +
                "To: " +
                getEmail() +
                " Subject: " +
                getSubject() +
                " Message: " +
                message;

        System.out.println(builder);
    }

    public String getEmail() {
        return email;
    }

    public String getSubject() {
        return subject;
    }
}
