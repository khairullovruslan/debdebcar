package ru.itis.khairullovruslan.controllers.mvc;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.khairullovruslan.service.impl.OAuthServiceImpl;

@Controller
@RequestMapping("/oauth")
@RequiredArgsConstructor
public class OAuthController {
    private static final Logger log = LoggerFactory.getLogger(OAuthController.class);
    private final OAuthServiceImpl oAuthService;

    @GetMapping("/google")
    public String startGoogleAuth() {
        log.info("starting Google OAuth authentication process");
        try {
            String authUrl = oAuthService.generateAuthorizationUrl();
            log.info("generated authorization url: {}", authUrl);
            return "redirect:" + authUrl;
        } catch (Exception e) {
            log.error("error during Google OAuth authentication start", e);
            return "redirect:/auth/login?error=oauth_start";
        }
    }

    @GetMapping("/google/callback")
    public String handleGoogleCallback(
            @RequestParam("code") String code,
            @RequestParam("state") String state,
            HttpServletRequest request) {
        log.info("received OAuth callback with state: {}", state);
        try {
            Authentication authentication = oAuthService.handleCallback(code, state);
            
            SecurityContext securityContext = SecurityContextHolder.getContext();
            securityContext.setAuthentication(authentication);
            
            HttpSession session = request.getSession(true);
            session.setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, 
                securityContext
            );
            
            log.info("ыuccessfully processed OAuth callback");
            return "redirect:/";
        } catch (Exception e) {
            log.error("error during OAuth callback processing", e);
            return "redirect:/auth/login?error=oauth";
        }
    }
} 