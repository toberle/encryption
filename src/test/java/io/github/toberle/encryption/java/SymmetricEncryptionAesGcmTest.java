package io.github.toberle.encryption.java;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SymmetricEncryptionAesGcmTest {

    SymmetricEncryption aesGcmEncryption = new SymmetricEncryptionAesGcm();

    @BeforeEach
    void setUp() throws Exception {
        aesGcmEncryption.generateKey();
    }

    @Test
    void encrypt() throws Exception {
        final String dataToEncrypt = "This is test data (AES) " + LocalDateTime.now();

        Pair<byte[], byte[]> encrypted = aesGcmEncryption.encrypt(dataToEncrypt);

        String decrypted = aesGcmEncryption.decrypt(encrypted.getLeft(), encrypted.getRight());

        assertEquals(dataToEncrypt, decrypted);
    }
}