package io.github.toberle.encryption.jose;

public interface Jwe {

    void generateKey() throws Exception;

    String encrypt(String data) throws Exception;

    String decrypt(String encryptedData) throws Exception;
}
