package com.example.skydelivery.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "sky.jwt")
public class JwtProperties {
    private String adminSecretKey;
    private String userSecretKey;
    private Long adminTtl;
    private Long userTtl;
    private String adminTokenName;
    private String userTokenName;
}
