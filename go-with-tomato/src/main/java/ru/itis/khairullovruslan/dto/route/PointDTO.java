package ru.itis.khairullovruslan.dto.route;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Point.*;

@Schema(description = "Данные географической точки")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PointDTO {
    @Schema(description = "Координаты точки")
    @Valid
    @NotNull(message = COORDINATE_NOT_BLANK)
    @JsonProperty("point")
    private CoordPoint coordPoint;

    @Schema(description = "Название места", example = "Казанский Кремль")
    @NotBlank(message = NAME_NOT_BLANK)
    @JsonProperty("name")
    private String name;

    @Schema(description = "Страна", example = "Россия")
    @NotBlank(message = COUNTRY_NOT_BLANK)
    @JsonProperty("country")
    private String country;

    @Schema(description = "Регион/область", example = "Республика Татарстан")
    @JsonProperty("state")
    private String state;

    @Schema(description = "Тип объекта в OpenStreetMap", example = "tourism")
    @JsonProperty("osm_value")
    private String osmValue;

    @Schema(description = "Координаты точки")
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CoordPoint {
        @Schema(description = "Широта", example = "55.798", minimum = "-90", maximum = "90")
        @NotNull(message = LAT_NOT_BLANK)
        @JsonProperty("lat")
        private Double lat;

        @Schema(description = "Долгота", example = "49.106", minimum = "-180", maximum = "180")
        @NotNull(message = LNG_NOT_BLANK)
        @JsonProperty("lng")
        private Double lng;
    }
}
