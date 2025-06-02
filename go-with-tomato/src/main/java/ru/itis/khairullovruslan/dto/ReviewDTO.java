package ru.itis.khairullovruslan.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.*;
import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.dto.user.UserDTO;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Review.*;

@Schema(description = "Данные отзыва о поездке")
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReviewDTO {
    @Schema(description = "Идентификатор отзыва", example = "1")
    private Long id;

    @Schema(description = "Автор отзыва")
    private UserDTO owner;

    @Schema(description = "Поездка, к которой относится отзыв")
    private TripDTO trip;

    @Schema(description = "Оценка поездки", example = "5", minimum = "1", maximum = "5")
    @JsonProperty("rating")
    @Min(value = 1, message = RATING_MIN_VALUE)
    @Max(value = 5, message = RATING_MAX_VALUE)
    private int rating;

    @Schema(description = "Текст отзыва", example = "Отличная поездка, водитель очень вежливый", maxLength = 350)
    @Size(max = 350, message = DESCRIPTION_MAX_LENGTH)
    @JsonProperty("reviewText")
    private String description;
}
