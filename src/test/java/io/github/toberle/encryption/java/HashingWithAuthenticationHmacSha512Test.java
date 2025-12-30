package io.github.toberle.encryption.java;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class HashingWithAuthenticationHmacSha512Test {

    HashingWithAuthentication hashingWithAuthenticationHmacSha512 = new HashingWithAuthenticationHmacSha512();

    @BeforeEach
    void setUp() throws Exception {
        hashingWithAuthenticationHmacSha512.generateKey();
    }

    @Test
    void test() throws Exception {

        byte[] mac1 = hashingWithAuthenticationHmacSha512.hashWithAuthentication("test-1");

        byte[] mac2 = hashingWithAuthenticationHmacSha512.hashWithAuthentication("test-2");

        byte[] mac3SameAsMac1 = hashingWithAuthenticationHmacSha512.hashWithAuthentication("test-1");

        assertFalse(Arrays.equals(mac1, mac2));
        assertArrayEquals(mac1, mac3SameAsMac1);


        hashingWithAuthenticationHmacSha512.generateKey();
        byte[] mac4 = hashingWithAuthenticationHmacSha512.hashWithAuthentication("test-1");

        assertFalse(Arrays.equals(mac1, mac4));
    }
}