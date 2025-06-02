package ru.itis.khairullovruslan.dto.route;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;
import ru.itis.khairullovruslan.dto.PointDTO;

import java.util.List;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Route.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class RouteDTO {
    private Long id;

    @Valid
    @NotNull(message = START_POINT_NOT_BLANK)
    @JsonProperty("start")
    private PointDTO start;

    @Valid
    @JsonProperty("others")
    private List<PointDTO> others;

    @Valid
    @NotNull(message = FINISH_POINT_NOT_BLANK)
    @JsonProperty("finish")
    private PointDTO finish;

    @Positive(message = DISTANCE_MUST_BE_POSITIVE)
    @JsonProperty("distance")
    private double distance;
}
