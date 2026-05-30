package com.trelloapp.identity.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Data;

@ConfigurationProperties(prefix = "app")
@Data
public class AppConfig {
    private String jwtIssuer;
    private String jwtKeyId;
    private long jwtAccessTokenAge;

}
