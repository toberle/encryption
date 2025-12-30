package io.github.toberle.encryption.java;

public interface AsymmetricEncryption {

    void generateKeyPair() throws Exception;

    byte[] encrypt(String plainData, byte[] publicKeyInBase64) throws Exception;

    String decrypt(byte[] encryptedDataInBase64, byte[] privateKeyInBase64) throws Exception;

    byte[] getPublicKey();

    byte[] getPrivateKey();
}
