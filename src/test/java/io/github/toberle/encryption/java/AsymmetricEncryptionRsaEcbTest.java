package io.github.toberle.encryption.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AsymmetricEncryptionRsaEcbTest {

    AsymmetricEncryption rsaEncryption = new AsymmetricEncryptionRsaEcb();

    @BeforeEach
    void setUp() throws Exception {
        rsaEncryption.generateKeyPair();
    }

    @Test
    void encrypt() throws Exception {
        final String testData = "This is test data (RSA) " + LocalDateTime.now();

        byte[] publicKey = rsaEncryption.getPublicKey();
        byte[] encrypted = rsaEncryption.encrypt(testData, publicKey);

        byte[] privateKey = rsaEncryption.getPrivateKey();
        String decrypted = rsaEncryption.decrypt(encrypted, privateKey);

        assertEquals(testData, decrypted);
    }
}