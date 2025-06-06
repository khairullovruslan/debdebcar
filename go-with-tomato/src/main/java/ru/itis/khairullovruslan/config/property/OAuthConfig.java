package ru.itis.khairullovruslan.config.property;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import lombok.Data;

@Data
@Configuration
@ConfigurationProperties(prefix = "oauth2.google")
public class OAuthConfig {
    private String clientId;
    private String clientSecret;
    private String redirectUri;
    private String authorizationEndpoint = "https://accounts.google.com/o/oauth2/v2/auth";
    private String tokenEndpoint = "https://oauth2.googleapis.com/token";
    private String userInfoEndpoint = "https://www.googleapis.com/oauth2/v3/userinfo";
    private String scope = "email profile openid";
} 