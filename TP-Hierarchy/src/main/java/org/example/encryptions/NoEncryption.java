package org.example.encryptions;

import org.example.abstractions.EncryptionStrategy;

public class NoEncryption implements EncryptionStrategy {

    @Override
    public String encrypt(String message) {
        return message;
    }
}
