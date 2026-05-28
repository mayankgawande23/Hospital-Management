package com.example.JPA.Hibernate.SpringBoot.Security;

import com.example.JPA.Hibernate.SpringBoot.Respository.UserRepository;
import com.example.JPA.Hibernate.SpringBoot.Service.AuthService;
import com.example.JPA.Hibernate.SpringBoot.dto.LoginResponsedto;
import com.example.JPA.Hibernate.SpringBoot.entity.User;
import com.example.JPA.Hibernate.SpringBoot.entity.type.AuthProviderType;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class oAuth2SuccessHandler implements AuthenticationSuccessHandler {
    private final AuthService authService;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;
        System.out.println("Token "+ token);

        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        System.out.println(authentication);

        String registrationId = token.getAuthorizedClientRegistrationId();
        System.out.println(registrationId);

       ResponseEntity<LoginResponsedto> loginResponsedtoResponseEntity= authService.handleOAuth2LoginRequest(oAuth2User, registrationId);

       response.setStatus(loginResponsedtoResponseEntity.getStatusCode().value());
       response.setContentType(MediaType.APPLICATION_JSON_VALUE);;
       response.getWriter().write(objectMapper.writeValueAsString(loginResponsedtoResponseEntity.getBody()));




    }
}
