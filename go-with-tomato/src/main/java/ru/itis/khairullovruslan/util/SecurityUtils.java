package ru.itis.khairullovruslan.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.UserUnauthorizedException;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

import java.security.Principal;

@Component
public class SecurityUtils {
    public static Long getCurrentUserId(UserDetailsImpl userDetails) {
        if (userDetails == null) {
            throw new UserUnauthorizedException("Ошибка авторизации");
        }
        return userDetails.getUser().getId();
    }

    public Long getCurrentUserId(Principal principal) {
        if (principal == null) {
            throw new UserUnauthorizedException("Ошибка авторизации");
        }
        
        Authentication authentication;
        if (principal instanceof Authentication) {
            authentication = (Authentication) principal;
        } else {
            authentication = SecurityContextHolder.getContext().getAuthentication();
        }
        
        if (authentication == null || !authentication.isAuthenticated() || 
            !(authentication.getPrincipal() instanceof UserDetailsImpl)) {
            throw new UserUnauthorizedException("Ошибка авторизации");
        }
        
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return userDetails.getUser().getId();
    }

    public boolean isCurrentUserId(Long userId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.getPrincipal() instanceof UserDetailsImpl) {
            UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
            return userDetails.getUser().getId().equals(userId);
        }
        return false;
    }
}
