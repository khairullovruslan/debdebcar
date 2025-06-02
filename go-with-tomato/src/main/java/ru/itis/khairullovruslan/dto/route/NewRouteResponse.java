package ru.itis.khairullovruslan.dto.route;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Route.INFORMATION_NOT_BLANK;
import static ru.itis.khairullovruslan.util.validation.ValidationMessages.Route.INFORMATION_TYPE_NOT_BLANK;

@Builder
public record NewRouteResponse(
        @Valid
        @NotNull(message = INFORMATION_NOT_BLANK)
        @JsonProperty("routeInfo")
        RouteDTO routeDTO,

        @NotNull(message = INFORMATION_TYPE_NOT_BLANK)
        @JsonProperty("infoType")
        String type
) {}
