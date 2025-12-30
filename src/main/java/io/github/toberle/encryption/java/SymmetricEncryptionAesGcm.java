package io.github.toberle.encryption.java;


import org.apache.commons.lang3.tuple.Pair;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;


public class SymmetricEncryptionAesGcm implements SymmetricEncryption {

    private static final int GCM_AUTHENTICATION_TAG_LENGTH_BITS = 128;

    private SecretKey secretKey;

    @Override
    public void generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        secretKey = keyGenerator.generateKey();
    }

    @Override
    public Pair<byte[], byte[]> encrypt(String plainData) throws Exception {

        byte[] dataToEncrypt = plainData.getBytes(StandardCharsets.UTF_8);

        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_AUTHENTICATION_TAG_LENGTH_BITS, iv));
        byte[] cipherText = cipher.doFinal(dataToEncrypt);

        return Pair.of(cipherText, iv);
    }

    @Override
    public String decrypt(byte[] dataToDecrypt, byte[] iv) throws Exception {

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(GCM_AUTHENTICATION_TAG_LENGTH_BITS, iv));
        byte[] plainText = cipher.doFinal(dataToDecrypt);

        return new String(plainText, StandardCharsets.UTF_8);
    }

    @Override
    public byte[] getKey() {
        return secretKey.getEncoded();
    }
}
