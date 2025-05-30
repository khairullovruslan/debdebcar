package ru.itis.khairullovruslan.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.User.*;
import static ru.itis.khairullovruslan.util.validation.ValidationValues.User.*;

@Builder
public record UserEditDTO(
        @NotBlank(message = LOGIN_NOT_BLANK)
        @Size(min = LOGIN_MIX_SIZE_VALUE, message = LOGIN_MIN_SIZE)
        @Size(max = LOGIN_MAX_SIZE_VALUE, message = LOGIN_MAX_SIZE)
        String login,

        @Email(message = EMAIL_VALID)
        @NotBlank(message = EMAIL_NOT_BLANK)
        @Size(max = EMAIL_MAX_SIZE_VALUE, message = EMAIL_MAX_SIZE)
        String email,

        @Pattern(regexp = PHONE_PATTERN, message = PHONE_VALID)
        String phoneNumber) {
}
