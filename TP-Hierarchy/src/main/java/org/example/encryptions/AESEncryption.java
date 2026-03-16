package org.example.encryptions;

import org.example.abstractions.EncryptionStrategy;

public class AESEncryption implements EncryptionStrategy {

    @Override
    public String encrypt(String message) {
        return "AES: " + message;
    }
}
