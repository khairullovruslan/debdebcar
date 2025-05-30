package ru.itis.khairullovruslan.util.validation.validator.user;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.validation.annotation.user.ValidUniqueLogin;

@RequiredArgsConstructor
public class LoginValidator implements ConstraintValidator<ValidUniqueLogin, String> {
    private final UserRepository userRepository;

    @Override
    public boolean isValid(String login, ConstraintValidatorContext context) {
        return userRepository.existsByLogin(login);
    }


}