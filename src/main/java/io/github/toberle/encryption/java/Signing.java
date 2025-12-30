package io.github.toberle.encryption.java;

public interface Signing {

    void generateKeyPair() throws Exception;

    byte[] sign(String data, byte[] privateKey) throws Exception;

    boolean verify(String data, byte[] signature, byte[] publicKey) throws Exception;

    byte[] getPublicKey();

    byte[] getPrivateKey();
}
