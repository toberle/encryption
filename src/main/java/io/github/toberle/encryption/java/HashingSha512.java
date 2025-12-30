package io.github.toberle.encryption.java;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class HashingSha512 implements Hashing {

    @Override
    public byte[] hash(String data) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
        messageDigest.update(data.getBytes(StandardCharsets.UTF_8));
        return messageDigest.digest();
    }
}
