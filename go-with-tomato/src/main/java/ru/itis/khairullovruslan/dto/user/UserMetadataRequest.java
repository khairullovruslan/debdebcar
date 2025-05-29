package ru.itis.khairullovruslan.dto.user;

import lombok.Builder;
import ru.itis.khairullovruslan.dto.ReviewDTO;

import java.util.List;

@Builder
public record UserMetadataRequest(
        Integer tripCount,
        Integer reviewCount,
        Double rating
) {
}
