package io.github.toberle.encryption.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SigningEcdsaTest {

    Signing ecdsaSigning = new SigningEcdsa();

    @BeforeEach
    void setUp() throws Exception {
        ecdsaSigning.generateKeyPair();
    }

    @Test
    void sign() throws Exception {
        final String testData = "This is test data (ECDSA Signing) " + java.time.LocalDateTime.now();

        byte[] privateKey = ecdsaSigning.getPrivateKey();
        byte[] signature = ecdsaSigning.sign(testData, privateKey);

        byte[] publicKey = ecdsaSigning.getPublicKey();
        boolean signatureMatching = ecdsaSigning.verify(testData, signature, publicKey);

        assertTrue(signatureMatching);
    }
}