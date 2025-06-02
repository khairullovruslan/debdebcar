package ru.itis.khairullovruslan.dto.route;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.util.List;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Route.*;

@Schema(description = "Данные маршрута")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class RouteDTO {
    @Schema(description = "Идентификатор маршрута", example = "1")
    private Long id;

    @Schema(description = "Начальная точка маршрута")
    @Valid
    @NotNull(message = START_POINT_NOT_BLANK)
    @JsonProperty("start")
    private PointDTO start;

    @Schema(description = "Промежуточные точки маршрута")
    @Valid
    @JsonProperty("others")
    private List<PointDTO> others;

    @Schema(description = "Конечная точка маршрута")
    @Valid
    @NotNull(message = FINISH_POINT_NOT_BLANK)
    @JsonProperty("finish")
    private PointDTO finish;

    @Schema(description = "Расстояние маршрута в километрах", example = "150.5", minimum = "0")
    @Positive(message = DISTANCE_MUST_BE_POSITIVE)
    @JsonProperty("distance")
    private double distance;
}
