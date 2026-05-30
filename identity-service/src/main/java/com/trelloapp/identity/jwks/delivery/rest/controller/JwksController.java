package com.trelloapp.identity.jwks.delivery.rest.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/.well-known/jwks.json")
@RequiredArgsConstructor
public class JwksController {
    private final RSAKey rsaKey;
    @GetMapping("/jwks.json")
    public Map<String, Object> jwksHandler() {
        return new JWKSet(rsaKey.toPublicJWK()).toJSONObject();
    }
}
