package io.github.toberle.encryption.java;


import org.apache.commons.lang3.tuple.Pair;

public interface SymmetricEncryption {

    void generateKey() throws Exception;

    Pair<byte[], byte[]> encrypt(String plainData) throws Exception;

    String decrypt(byte[] encryptedDataInBase64, byte[] ivInBase64) throws Exception;

    byte[] getKey();
}
