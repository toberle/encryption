package io.github.toberle.encryption.jose;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class JweAes256CbcHmacShaTest {

    JweAes256CbcHmacSha jweAes256CbcHmacSha = new JweAes256CbcHmacSha();

    @BeforeEach
    void setUp() throws Exception {
        jweAes256CbcHmacSha.generateKey();
    }

    @Test
    void encryptAndDecrypt() throws Exception {
        String testData = "Test " + LocalDateTime.now();

        String encrypted = jweAes256CbcHmacSha.encrypt(testData);

        String decrypted = jweAes256CbcHmacSha.decrypt(encrypted);

        assertNotEquals(encrypted, testData);
        assertEquals(testData, decrypted);
    }
}