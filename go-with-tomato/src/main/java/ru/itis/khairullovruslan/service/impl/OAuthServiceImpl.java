package ru.itis.khairullovruslan.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import ru.itis.khairullovruslan.config.property.OAuthConfig;
import ru.itis.khairullovruslan.entity.ERole;
import ru.itis.khairullovruslan.entity.Role;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.RoleRepository;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

import java.security.SecureRandom;
import java.util.*;

@Service
@RequiredArgsConstructor
public class OAuthServiceImpl {
    private final OAuthConfig oAuthConfig;
    private final RestTemplate restTemplate;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final Map<String, String> stateStore = new HashMap<>();

    public String generateAuthorizationUrl() {
        String state = generateState();
        stateStore.put(state, System.currentTimeMillis() + "");

        return String.format("%s?client_id=%s&redirect_uri=%s&response_type=code&scope=%s&state=%s&access_type=offline&prompt=consent",
                oAuthConfig.getAuthorizationEndpoint(),
                oAuthConfig.getClientId(),
                oAuthConfig.getRedirectUri(),
                oAuthConfig.getScope(),
                state);
    }

    public Authentication handleCallback(String code, String state) {
        // Проверяем state
        if (!stateStore.containsKey(state)) {
            throw new IllegalStateException("Invalid state parameter");
        }
        stateStore.remove(state);

        String accessToken = getAccessToken(code);
        
        // Получаем информацию о пользователе
        JsonNode userInfo = getUserInfo(accessToken);
        
        // Создаем или получаем пользователя
        UserEntity user = getOrCreateUser(userInfo);
        
        // Создаем authentication
        UserDetailsImpl userDetails = new UserDetailsImpl(user);
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities());
        
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return authentication;
    }

    private String getAccessToken(String code) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("client_id", oAuthConfig.getClientId());
        body.add("client_secret", oAuthConfig.getClientSecret());
        body.add("code", code);
        body.add("redirect_uri", oAuthConfig.getRedirectUri());
        body.add("grant_type", "authorization_code");

        HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);
        
        ResponseEntity<JsonNode> response = restTemplate.postForEntity(
                oAuthConfig.getTokenEndpoint(),
                request,
                JsonNode.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            throw new RuntimeException("failed to get access token");
        }

        return response.getBody().get("access_token").asText();
    }

    private JsonNode getUserInfo(String accessToken) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        HttpEntity<?> request = new HttpEntity<>(headers);

        ResponseEntity<JsonNode> response = restTemplate.exchange(
                oAuthConfig.getUserInfoEndpoint(),
                HttpMethod.GET,
                request,
                JsonNode.class
        );

        if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
            throw new RuntimeException("Failed to get user info");
        }

        return response.getBody();
    }

    private UserEntity getOrCreateUser(JsonNode userInfo) {
        String email = userInfo.get("email").asText();
        return userRepository.findByEmail(email)
                .orElseGet(() -> createUser(userInfo));
    }

    private UserEntity createUser(JsonNode userInfo) {
        String email = userInfo.get("email").asText();
        String name = userInfo.get("name").asText();
        
        UserEntity user = new UserEntity();
        user.setEmail(email);
        user.setLogin(generateUniqueLogin(name));
        user.setPassword(generateRandomPassword());
        user.setPhotoUrl("d67c9a5f-ebcc-42ce-b91e-95047ab8e1aa-defaultProfilePhoto.png");
        
        Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("default role not found"));
        user.setRoles(new HashSet<>(Collections.singletonList(userRole)));
        
        return userRepository.save(user);
    }

    private String generateUniqueLogin(String baseName) {
        String login = baseName.toLowerCase().replaceAll("\\s+", "");
        while (userRepository.existsByLogin(login)) {
            login = baseName.toLowerCase().replaceAll("\\s+", "") + new Random().nextInt(1000);
        }
        return login;
    }

    private String generateRandomPassword() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    private String generateState() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
} 