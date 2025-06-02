package ru.itis.khairullovruslan.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import ru.itis.khairullovruslan.dto.ReviewDTO;

import java.util.ArrayList;
import java.util.List;

@Schema(description = "Данные пользователя")
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    @Schema(description = "Идентификатор пользователя", example = "1")
    private Long id;

    @Schema(description = "Логин пользователя", example = "john_doe")
    private String login;
    
    @Schema(description = "Email пользователя", example = "john@example.com")
    private String email;
    
    @Schema(description = "Номер телефона", example = "+7(999)999-99-99")
    private String phoneNumber;

    @Schema(description = "URL фотографии профиля", example = "https://example.com/photos/avatar.jpg")
    private String photoUrl;
    
    @Schema(description = "Метаданные пользователя")
    private UserMetadataRequest metadata;
    
    @Schema(description = "Список отзывов пользователя")
    @Builder.Default
    private List<ReviewDTO> reviews = new ArrayList<>();
}
