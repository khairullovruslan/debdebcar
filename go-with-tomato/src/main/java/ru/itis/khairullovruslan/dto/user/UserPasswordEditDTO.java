package ru.itis.khairullovruslan.dto.user;

import lombok.Builder;

@Builder
public record UserPasswordEditDTO(
        String oldPassword,

//        @ValidPassword
        String newPassword,
        String repeatPassword) {
}

