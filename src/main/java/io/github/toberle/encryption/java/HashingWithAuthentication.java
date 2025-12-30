package io.github.toberle.encryption.java;

public interface HashingWithAuthentication {

    void generateKey() throws Exception;

    byte[] hashWithAuthentication(String data) throws Exception;
}
