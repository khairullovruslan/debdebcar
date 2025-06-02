package ru.itis.khairullovruslan.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.util.validation.ValidationMessages;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Review.*;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReviewDTO {
    private Long id;
    private UserDTO owner;
    private TripDTO trip;

    @JsonProperty("rating")
    @Min(value = 1, message = RATING_MIN_VALUE)
    @Max(value = 5, message = RATING_MAX_VALUE)
    private int rating;

    @Size(max = 350, message = DESCRIPTION_MAX_LENGTH)
    @JsonProperty("reviewText")
    private String description;
}
