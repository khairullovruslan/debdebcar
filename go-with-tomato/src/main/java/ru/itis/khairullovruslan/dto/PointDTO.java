package ru.itis.khairullovruslan.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Point.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PointDTO {
    @Valid
    @NotNull(message = COORDINATE_NOT_BLANK)
    @JsonProperty("point")
    private CoordPoint coordPoint;

    @NotBlank(message = NAME_NOT_BLANK)
    @JsonProperty("name")
    private String name;

    @NotBlank(message = COUNTRY_NOT_BLANK)
    @JsonProperty("country")
    private String country;

    @JsonProperty("state")
    private String state;

    @JsonProperty("osm_value")
    private String osmValue;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CoordPoint {
        @NotNull(message = LAT_NOT_BLANK)
        @JsonProperty("lat")
        private Double lat;

        @NotNull(message = LNG_NOT_BLANK)
        @JsonProperty("lng")
        private Double lng;
    }
}
