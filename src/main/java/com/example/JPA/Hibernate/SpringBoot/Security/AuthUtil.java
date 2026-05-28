package com.example.JPA.Hibernate.SpringBoot.Security;

import com.example.JPA.Hibernate.SpringBoot.entity.User;
import com.example.JPA.Hibernate.SpringBoot.entity.type.AuthProviderType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Slf4j
@Component
public class AuthUtil {
    @Value("${jwt.secretKey}")
    private String jwtSecretKey;

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(User user) {
        return Jwts.builder()
                .subject( user.getUsername())
                .claim("userId", user.getId().toString())
                .issuedAt(new Date())
                .setExpiration((new Date(System.currentTimeMillis() + 1000*60*60)))
                .signWith(getSecretKey())
                .compact();
    }

    public String getUsernameFromToken(String token) {
       Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

       return claims.getSubject();
    }

    public AuthProviderType findProviderTypeByRegistrationId(String registrationId) {
        return switch(registrationId.toLowerCase()){
            case "google" -> AuthProviderType.GOOGLE;
            case "github" -> AuthProviderType.GITHUB;
            case "microsoft" -> AuthProviderType.MICROSOFT;
            default -> throw new IllegalArgumentException("unsupported Auth provider" + registrationId);
        };
    }

    public String determineProviderIdFromOauth2User(OAuth2User oAuth2User, String registrationId) {
        String providerId = switch(registrationId.toLowerCase()){
            case "google" -> oAuth2User.getAttribute("sub");
            case "github" -> oAuth2User.getAttribute("id");
            default -> {
                log.error("unsupported provider {}", registrationId);
                throw new IllegalArgumentException("unsupported oAuth2Provider"+ registrationId);
            }
        };

        if(providerId == null || providerId.isBlank()){
          throw new IllegalArgumentException("provider id is not found for provider {}");
        }

        return providerId;
    }

    public String determineUsernameFromoAuth2User(OAuth2User oAuth2User, String registrationId, String providerId) {
        String email = oAuth2User.getAttribute("email");
        if(email != null && !email.isBlank()){
            return email;
        }
        return switch(registrationId.toLowerCase()){
            case "google" -> oAuth2User.getAttribute("sub");
            case "github" -> oAuth2User.getAttribute("id");
            default -> providerId;
        };
    }
}


