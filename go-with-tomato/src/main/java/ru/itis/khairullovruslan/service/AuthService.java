package ru.itis.khairullovruslan.service;

import org.springframework.security.core.userdetails.UserDetails;
import ru.itis.khairullovruslan.dto.user.UserRegistrationDTO;

public interface AuthService {
    void register(UserRegistrationDTO registrationDTO);

    void update(UserDetails userDetails);
} 