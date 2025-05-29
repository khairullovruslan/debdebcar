package ru.itis.khairullovruslan.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.entity.UserEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class TripDTO {
    private Long id;

    private RouteDTO route;

    @JsonProperty("tripDateTime")
//    @ValidTripDateTime
    private LocalDateTime tripDateTime;

    @JsonProperty("availableSeats")
//    @ValidTripAvailableSeats
    private Integer availableSeats;

    @JsonProperty("price")
//    @ValidTripPrice
    private BigDecimal price;

    private TripStatus status;

    private String tripDateTimeFormatted;

    private UserDTO owner;
    private Set<UserDTO> participants = new HashSet<>();


}
