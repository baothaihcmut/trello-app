package com.trelloapp.identity.jwks.usecase.impl;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import com.trelloapp.identity.infrastructure.config.AppConfig;
import com.trelloapp.identity.jwks.usecase.JwksUsecase;
import com.trelloapp.identity.user.domain.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class JwksUsecaseImpl implements JwksUsecase {
    private final RSAKey rsaKey;
    private final AppConfig appConfig;
    @Override
    public String generateToken(User user) throws Exception {
        JWSSigner signer =
                new RSASSASigner(rsaKey.toPrivateKey());

        JWTClaimsSet claims = new JWTClaimsSet.Builder()
                .subject(user.getId().toString())
                .issuer(appConfig.getJwtIssuer())
                .expirationTime(
                        Date.from(
                                Instant.now().plusSeconds(appConfig.getJwtAccessTokenAge())
                        )
                )
                .build();

        SignedJWT jwt = new SignedJWT(
                new JWSHeader.Builder(JWSAlgorithm.RS256)
                        .keyID(rsaKey.getKeyID())
                        .build(),
                claims
        );

        jwt.sign(signer);
        return jwt.serialize();
    }
}
