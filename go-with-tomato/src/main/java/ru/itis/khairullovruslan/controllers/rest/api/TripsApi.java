package ru.itis.khairullovruslan.controllers.rest.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

@RequestMapping("/api/trips")
@Tag(name = "Поездки", description = "Endpoints для работы с поездками")
public interface TripsApi {
    @Operation(summary = "Создание новой поездки",
            description = "Создает новую поездку по указанному маршруту")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Поездка успешно создана",
                    content = @Content(schema = @Schema(implementation = Long.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "404", description = "Маршрут не найден")
    })
    @PostMapping("/{routeId}")
    @ResponseStatus(HttpStatus.CREATED)
    Long create(@Parameter(description = "ID маршрута") @PathVariable(name = "routeId") Long routeId,
                @Parameter(description = "Данные поездки") @RequestBody @Valid TripDTO tripDTO,
                @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);

    @Operation(summary = "Бронирование места в поездке",
            description = "Бронирует место в поездке для текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Место успешно забронировано"),
            @ApiResponse(responseCode = "400", description = "Нет свободных мест"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "404", description = "Поездка не найдена")
    })
    @PostMapping("/take/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void bookPlace(@Parameter(description = "ID поездки") @PathVariable(name = "tripId") Long tripId,
                   @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);

    @Operation(summary = "Отмена бронирования",
            description = "Отменяет бронирование места в поездке")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Бронирование успешно отменено"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "403", description = "Нет прав на отмену бронирования"),
            @ApiResponse(responseCode = "404", description = "Поездка или бронирование не найдены")
    })
    @PostMapping("/cancel/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void cancelBooking(@Parameter(description = "ID поездки") @PathVariable(name = "tripId") Long tripId,
                       @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);

    @Operation(summary = "Отмена поездки владельцем",
            description = "Отменяет всю поездку (доступно только владельцу поездки)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Поездка успешно отменена"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "403", description = "Нет прав на отмену поездки"),
            @ApiResponse(responseCode = "404", description = "Поездка не найдена")
    })
    @PostMapping("/owner/cancel/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void cancelTrip(@Parameter(description = "ID поездки") @PathVariable(name = "tripId") Long tripId,
                    @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);
}
