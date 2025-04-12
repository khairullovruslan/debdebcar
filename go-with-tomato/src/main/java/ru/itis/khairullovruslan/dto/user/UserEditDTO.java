package ru.itis.khairullovruslan.dto.user;

import lombok.Builder;

@Builder
public record UserEditDTO(
        String login,
//        @Email
        String email,
//        @ValidPhoneNumber
        String phoneNumber) {
}
