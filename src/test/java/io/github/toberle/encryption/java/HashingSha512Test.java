package io.github.toberle.encryption.java;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class HashingSha512Test {

    Hashing hashingSha512 = new HashingSha512();

    @Test
    void test() throws Exception {

        byte[] hash1 = hashingSha512.hash("test-1");

        byte[] hash2 = hashingSha512.hash("test-2");

        byte[] hash3SameAsHash1 = hashingSha512.hash("test-1");

        assertFalse(Arrays.equals(hash1, hash2));
        assertArrayEquals(hash1, hash3SameAsHash1);
    }
}