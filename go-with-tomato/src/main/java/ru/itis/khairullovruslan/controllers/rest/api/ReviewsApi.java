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
import ru.itis.khairullovruslan.dto.ReviewDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

@RequestMapping("/api/reviews")
@Tag(name = "Отзывы", description = "Endpoints для работы с отзывами о поездках")
public interface ReviewsApi {
    @Operation(summary = "Создание нового отзыва",
            description = "Создает новый отзыв о поездке от имени текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Отзыв успешно создан",
                    content = @Content(schema = @Schema(implementation = Long.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "404", description = "Поездка не найдена")
    })
    @PostMapping("/create/trip/{tripId}")
    @ResponseStatus(HttpStatus.CREATED)
    Long create(@Parameter(description = "ID поездки") @PathVariable(name = "tripId") Long tripId,
               @Parameter(description = "Данные отзыва") @RequestBody @Valid ReviewDTO reviewDTO,
               @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);
}
