package org.example.abstractions;

/**
 * @overview Définit le comportement générique des notifications.
 */
public interface Notification {

    /**
     * Envoie une notification.
     * @param message Le message à envoyer.
     */
    void send(String message);
}
