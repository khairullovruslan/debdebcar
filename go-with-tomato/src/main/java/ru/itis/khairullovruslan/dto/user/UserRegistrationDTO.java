package ru.itis.khairullovruslan.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record UserRegistrationDTO(
        @NotBlank(message = "Логин не может быть пустым")
        @Size(min = 3, max = 100, message = "Логин должен быть от 3 до 100 символов")
        String login,

        @NotBlank(message = "Пароль не может быть пустым")
        @Size(min = 6, message = "Пароль должен быть не менее 6 символов")
        String password,

        @NotBlank(message = "Email не может быть пустым")
        @Email(message = "Некорректный формат email")
        String email,

        @Pattern(regexp = "^\\+?[1-9]\\d{10,14}$", message = "Некорректный формат номера телефона")
        String phoneNumber,

        String photoUrl
) {}
