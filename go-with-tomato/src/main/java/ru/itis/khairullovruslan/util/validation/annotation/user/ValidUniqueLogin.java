package ru.itis.khairullovruslan.util.validation.annotation.user;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import ru.itis.khairullovruslan.util.validation.validator.user.LoginValidator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = LoginValidator.class)
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidUniqueLogin {

    String message() default "Логин не соответствует требованиям.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
