package ru.itis.khairullovruslan.dto.user;

import lombok.Builder;

@Builder
public record UserLoginDTO(
        String login,
        String password) {
}
