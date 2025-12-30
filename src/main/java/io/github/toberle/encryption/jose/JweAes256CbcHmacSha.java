package io.github.toberle.encryption.jose;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.DirectDecrypter;
import com.nimbusds.jose.crypto.DirectEncrypter;
import com.nimbusds.jose.jwk.OctetSequenceKey;
import com.nimbusds.jose.jwk.gen.OctetSequenceKeyGenerator;

import java.util.Date;
import java.util.UUID;

public class JweAes256CbcHmacSha implements Jwe {

    private OctetSequenceKey jwk;

    @Override
    public void generateKey() throws Exception {
        jwk = new OctetSequenceKeyGenerator(512)
                .keyID(UUID.randomUUID().toString())
                .algorithm(EncryptionMethod.A256CBC_HS512)
                .issueTime(new Date())
                .generate();
    }

    @Override
    public String encrypt(String data) throws Exception {

        JWEHeader header = new JWEHeader.Builder(JWEAlgorithm.DIR, EncryptionMethod.A256CBC_HS512).build();
        Payload payload = new Payload(data);

        JWEObject jweObject = new JWEObject(header, payload);
        jweObject.encrypt(new DirectEncrypter(jwk));

        return jweObject.serialize();
    }

    @Override
    public String decrypt(String encryptedData) throws Exception {

        JWEObject jweObject = JWEObject.parse(encryptedData);

        jweObject.decrypt(new DirectDecrypter(jwk));

        return jweObject.getPayload().toString();
    }
}
