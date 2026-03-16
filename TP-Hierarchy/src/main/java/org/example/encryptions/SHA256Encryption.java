package org.example.encryptions;

import org.example.abstractions.EncryptionStrategy;

public class SHA256Encryption implements EncryptionStrategy {

    @Override
    public String encrypt(String message) {
        return "SHA256: " + message;
    }
}
