package com.trelloapp.identity.infrastructure.config;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nimbusds.jose.jwk.RSAKey;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class JwtKeyConfig {
    private final AppConfig appConfig;
    @Bean
    public RSAKey rsaKey() throws Exception {

        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");
        

        generator.initialize(2048);

        KeyPair keyPair = generator.generateKeyPair();

        return new RSAKey.Builder(
                    (RSAPublicKey) keyPair.getPublic()
                )
                .privateKey(
                    (RSAPrivateKey) keyPair.getPrivate()
                )
                .keyID(appConfig.getJwtKeyId())
                .build();
    }
}
