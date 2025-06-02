package ru.itis.khairullovruslan.dto;

import lombok.Builder;
import ru.itis.khairullovruslan.dto.user.UserDTO;

import java.util.List;

@Builder
public record ProfileDto(
        UserDTO userDTO,
        List<ReviewDTO> reviewDTO
) {
}
