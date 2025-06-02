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
import ru.itis.khairullovruslan.dto.route.NewRouteResponse;
import ru.itis.khairullovruslan.dto.route.PointDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;

@RequestMapping("/api/routes")
@Tag(name = "Маршруты", description = "Endpoints для работы с маршрутами поездок")
public interface RouteApi {
    @Operation(summary = "Создание нового маршрута",
            description = "Создает новый маршрут от имени текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Маршрут успешно создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    void create(@Parameter(description = "Данные маршрута") @RequestBody @Valid NewRouteResponse routeResponse,
                @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);

    @Operation(summary = "Получение информации о маршруте",
            description = "Получает детальную информацию о маршруте через сервис GraphHopper")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Информация успешно получена",
                    content = @Content(schema = @Schema(implementation = HashMap.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные"),
            @ApiResponse(responseCode = "500", description = "Ошибка сервиса GraphHopper")
    })
    @PostMapping("/graph-hopper")
    @ResponseStatus(HttpStatus.OK)
    HashMap<String, String> getInfo(@Parameter(description = "Данные маршрута")
                                    @RequestBody NewRouteResponse newRouteResponse)
            throws URISyntaxException, IOException, InterruptedException;

    @Operation(summary = "Поиск точек по названию",
            description = "Поиск географических точек по их названию")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Точки успешно найдены",
                    content = @Content(schema = @Schema(implementation = PointDTO.class))),
            @ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            @ApiResponse(responseCode = "500", description = "Ошибка поиска точек")
    })
    @GetMapping("/points-search")
    @ResponseStatus(HttpStatus.OK)
    List<PointDTO> searchPoint(@Parameter(description = "Поисковый запрос")
                               @RequestParam(name = "q") String query)
            throws URISyntaxException, IOException, InterruptedException;
}