package ru.itis.khairullovruslan.controllers.rest.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.khairullovruslan.dto.user.UserLoginDTO;
import ru.itis.khairullovruslan.dto.user.UserRegistrationDTO;

@RequestMapping("/api/auth")
@Tag(name = "Аутентификация", description = "Endpoints для регистрации, входа и проверки аутентификации")
public interface AuthApi {

    @Operation(summary = "Проверка ролей пользователя",
            description = "Возвращает список ролей текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешная проверка",
                    content = @Content(schema = @Schema(implementation = Object.class))),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован")
    })
    @GetMapping("/check-roles")
    ResponseEntity<?> checkRoles();

    @Operation(summary = "Проверка статуса аутентификации",
            description = "Проверяет, аутентифицирован ли текущий пользователь")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешная проверка",
                    content = @Content(schema = @Schema(implementation = Object.class))),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован")
    })
    @GetMapping("/check")
    ResponseEntity<?> checkAuth();

    @Operation(summary = "Вход в систему",
            description = "Аутентификация пользователя по логину и паролю")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешная аутентификация",
                    content = @Content(schema = @Schema(implementation = Object.class))),
            @ApiResponse(responseCode = "401", description = "Неверные учетные данные"),
            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера")
    })
    @PostMapping("/login")
    ResponseEntity<?> signIn(@Parameter(description = "Данные для входа") @RequestBody UserLoginDTO userLoginDTO,
                             HttpServletRequest request);

    @Operation(summary = "Регистрация нового пользователя",
            description = "Создание новой учетной записи пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Успешная регистрация",
                    content = @Content(schema = @Schema(implementation = Object.class))),
            @ApiResponse(responseCode = "400", description = "Некорректные данные"),
            @ApiResponse(responseCode = "409", description = "Пользователь с таким логином уже существует")
    })
    @PostMapping("/sign-up")
    ResponseEntity<?> signUp(@Parameter(description = "Данные для регистрации")
                             @Valid @RequestBody UserRegistrationDTO registrationDTO);
}

