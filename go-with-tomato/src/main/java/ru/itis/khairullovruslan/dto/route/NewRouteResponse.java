package ru.itis.khairullovruslan.dto.route;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;


@Builder
public record NewRouteResponse(

        @JsonProperty("routeInfo")
        RouteDTO routeDTO,

        @JsonProperty("infoType")
        String type) {
}
