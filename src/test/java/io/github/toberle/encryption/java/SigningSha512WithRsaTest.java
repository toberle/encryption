package io.github.toberle.encryption.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SigningSha512WithRsaTest {

    Signing rsaSigning = new SigningSha512WithRsa();

    @BeforeEach
    void setUp() throws Exception {
        rsaSigning.generateKeyPair();
    }

    @Test
    void sign() throws Exception {
        final String testData = "This is test data (SHA512 with RSA Signing) " + LocalDateTime.now();

        byte[] privateKey = rsaSigning.getPrivateKey();
        byte[] signature = rsaSigning.sign(testData, privateKey);

        byte[] publicKey = rsaSigning.getPublicKey();
        boolean signatureMatching = rsaSigning.verify(testData, signature, publicKey);

        assertTrue(signatureMatching);
    }
}