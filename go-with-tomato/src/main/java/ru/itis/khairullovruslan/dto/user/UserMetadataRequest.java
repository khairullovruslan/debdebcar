package ru.itis.khairullovruslan.dto.user;

import lombok.Builder;

@Builder
public record UserMetadataRequest(
        Integer tripCount,
        Integer reviewCount,
        Double rating
) {
}
