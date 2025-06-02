package ru.itis.khairullovruslan.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.khairullovruslan.dto.user.UserRegistrationDTO;
import ru.itis.khairullovruslan.entity.ERole;
import ru.itis.khairullovruslan.entity.Role;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.RoleRepository;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.service.AuthService;

import java.util.Collections;
import java.util.HashSet;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.User.EMAIL_UNIQUE;
import static ru.itis.khairullovruslan.util.validation.ValidationMessages.User.LOGIN_UNIQUE;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    @Transactional
    public void register(UserRegistrationDTO registrationDTO) {
        if (userRepository.existsByLogin(registrationDTO.login())) {
            throw new IllegalArgumentException(LOGIN_UNIQUE);
        }
        if (userRepository.existsByEmail(registrationDTO.email())) {
            throw new IllegalArgumentException(EMAIL_UNIQUE);
        }

        UserEntity user = new UserEntity();
        user.setLogin(registrationDTO.login());
        user.setPassword(passwordEncoder.encode(registrationDTO.password()));
        user.setEmail(registrationDTO.email());
        user.setPhoneNumber(registrationDTO.phoneNumber());
        user.setPhotoUrl("d67c9a5f-ebcc-42ce-b91e-95047ab8e1aa-defaultProfilePhoto.png");
        Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Роль USER не найдена"));
        user.setRoles(new HashSet<>(Collections.singletonList(userRole)));

        userRepository.save(user);
    }

    @Override
    public void update(UserDetails userDetails) {
        Authentication newAuth = new UsernamePasswordAuthenticationToken(
                userDetails,
                userDetails.getPassword(),
                userDetails.getAuthorities()
        );

        SecurityContextHolder.getContext().setAuthentication(newAuth);
    }
} 