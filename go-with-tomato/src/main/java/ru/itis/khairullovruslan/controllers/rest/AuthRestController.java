package ru.itis.khairullovruslan.controllers.rest;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.user.UserLoginDTO;
import ru.itis.khairullovruslan.dto.user.UserRegistrationDTO;
import ru.itis.khairullovruslan.service.AuthService;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthRestController {

    private static final Logger log = LoggerFactory.getLogger(AuthRestController.class);
    
    private final AuthenticationManager authenticationManager;
    private final AuthService authService;


    @GetMapping("/check")
    public ResponseEntity<?> checkAuth() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> response = new HashMap<>();
        
        if (authentication != null && authentication.isAuthenticated() && 
            !authentication.getPrincipal().equals("anonymousUser")) {
            response.put("authenticated", true);
            response.put("username", authentication.getName());
            return ResponseEntity.ok(response);
        }
        
        response.put("authenticated", false);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<?> signIn(@RequestBody UserLoginDTO userLoginDTO, HttpServletRequest request) {
        log.info("Получен запрос на вход с логином: {}", userLoginDTO.login());
        
        try {
            UsernamePasswordAuthenticationToken authRequest = 
                new UsernamePasswordAuthenticationToken(userLoginDTO.login(), userLoginDTO.password());
            
            Authentication authentication = authenticationManager.authenticate(authRequest);
            
            SecurityContext securityContext = SecurityContextHolder.getContext();
            securityContext.setAuthentication(authentication);
            
            HttpSession session = request.getSession(true);
            session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, securityContext);
            
            Map<String, String> response = new HashMap<>();
            response.put("url", "/");
            return ResponseEntity.ok(response);
            
        } catch (BadCredentialsException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Неверный логин или пароль");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
            
        } catch (Exception e) {
            log.error("Ошибка при аутентификации", e);
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Произошла ошибка при входе в систему");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @PostMapping("/sign-up")
    public ResponseEntity<?> signUp(@Valid @RequestBody UserRegistrationDTO registrationDTO, BindingResult bindingResult) {
        log.info("Получен запрос на регистрацию пользователя с логином: {}", registrationDTO.login());

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = bindingResult.getFieldErrors().stream()
                    .collect(Collectors.toMap(
                            FieldError::getField,
                            FieldError::getDefaultMessage,
                            (error1, error2) -> error1
                    ));
            return ResponseEntity.badRequest().body(errors);
        }

        try {
            authService.register(registrationDTO);
            Map<String, String> response = new HashMap<>();
            response.put("url", "/auth/login");
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
            
        } catch (Exception e) {
            log.error("Ошибка при регистрации пользователя", e);
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Произошла ошибка при регистрации");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}

