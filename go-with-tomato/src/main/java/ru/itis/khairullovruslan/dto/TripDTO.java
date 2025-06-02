package ru.itis.khairullovruslan.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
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
import ru.itis.khairullovruslan.entity.UserEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Trip.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TripDTO {
    private Long id;

    private RouteDTO route;

    @NotNull(message = DATE_NOT_BLANK)
    @Future(message = DATE_MUST_BE_IN_FUTURE)
    @JsonProperty("tripDateTime")
    private LocalDateTime tripDateTime;

    @NotNull(message = AVAILABLE_SEATS_NOT_BLANK)
    @Min(value = 1, message = AVAILABLE_SEATS_MUST_BE_POSITIVE)
    @JsonProperty("availableSeats")
    private Integer availableSeats;

    @NotNull(message = PRICE_MUST_BE_NOT_BLANK)
    @Positive(message = PRICE_MUST_BE_POSITIVE)
    @JsonProperty("price")
    private BigDecimal price;

    private TripStatus status;

    private String tripDateTimeFormatted;

    private UserDTO owner;
    private Set<UserDTO> participants = new HashSet<>();
}
