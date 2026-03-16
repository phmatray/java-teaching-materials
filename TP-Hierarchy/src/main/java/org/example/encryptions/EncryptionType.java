package org.example.encryptions;

import org.example.abstractions.EncryptionStrategy;

public enum EncryptionType {
    NO_ENCRYPTION,
    AES_ENCRYPTION,
    SHA256_ENCRYPTION;

    public EncryptionStrategy getEncryptionStrategy() {
        return switch (this) {
            case NO_ENCRYPTION -> new NoEncryption();
            case AES_ENCRYPTION -> new AESEncryption();
            case SHA256_ENCRYPTION -> new SHA256Encryption();
        };
    }
}
