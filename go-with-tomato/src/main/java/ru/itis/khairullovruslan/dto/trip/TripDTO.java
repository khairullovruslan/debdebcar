package ru.itis.khairullovruslan.dto.trip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.entity.TripStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Trip.*;

@Schema(description = "Данные поездки")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TripDTO {
    @Schema(description = "Идентификатор поездки", example = "1")
    private Long id;

    @Schema(description = "Маршрут поездки")
    private RouteDTO route;

    @Schema(description = "Дата и время поездки", example = "2024-12-31T12:00:00")
    @NotNull(message = DATE_NOT_BLANK)
    @Future(message = DATE_MUST_BE_IN_FUTURE)
    @JsonProperty("tripDateTime")
    private LocalDateTime tripDateTime;

    @Schema(description = "Количество доступных мест", example = "3", minimum = "1")
    @NotNull(message = AVAILABLE_SEATS_NOT_BLANK)
    @Min(value = 1, message = AVAILABLE_SEATS_MUST_BE_POSITIVE)
    @JsonProperty("availableSeats")
    private Integer availableSeats;

    @Schema(description = "Цена поездки", example = "1000.00", minimum = "0")
    @NotNull(message = PRICE_MUST_BE_NOT_BLANK)
    @Positive(message = PRICE_MUST_BE_POSITIVE)
    @JsonProperty("price")
    private BigDecimal price;

    @Schema(description = "Статус поездки", example = "AVAILABLE")
    private TripStatus status;

    @Schema(description = "Отформатированные дата и время поездки", example = "31.12.2024 12:00")
    private String tripDateTimeFormatted;

    @Schema(description = "Владелец поездки")
    private UserDTO owner;

    @Schema(description = "Участники поездки")
    private Set<UserDTO> participants = new HashSet<>();
}
