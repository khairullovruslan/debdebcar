package ru.itis.khairullovruslan.util.validation.validator.user;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.validation.annotation.user.ValidUniqueEmail;

@RequiredArgsConstructor
public class EmailValidator implements ConstraintValidator<ValidUniqueEmail, String> {
    private final UserRepository userRepository;


    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        return userRepository.existsByEmail(email);

    }


}