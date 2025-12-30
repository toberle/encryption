package io.github.toberle.encryption.jose;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class JweAes256GcmTest {

    Jwe jweWithAes = new JweAes256Gcm();

    @BeforeEach
    void setUp() throws Exception {
        jweWithAes.generateKey();
    }

    @Test
    void encryptAndDecrypt() throws Exception {
        String testData = "Test " + LocalDateTime.now();

        String encrypted = jweWithAes.encrypt(testData);

        String decrypted = jweWithAes.decrypt(encrypted);

        assertNotEquals(encrypted, testData);
        assertEquals(testData, decrypted);
    }
}