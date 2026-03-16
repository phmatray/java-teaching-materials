package org.example.decorators;

import org.example.abstractions.EncryptionStrategy;
import org.example.abstractions.Notification;

/**
 * @overview Encrypte un message avant de l'envoyer.
 */
public class EncryptionDecorator extends NotificationDecorator {

    private final EncryptionStrategy encryptionStrategy;

    public EncryptionDecorator(Notification notification, EncryptionStrategy encryptionStrategy) {
        super(notification);
        this.encryptionStrategy = encryptionStrategy;
    }

    @Override
    public void send(String message) {
        System.out.println("Encrypting message...");
        message = encryptionStrategy.encrypt(message);
        super.send(message);
    }
}
