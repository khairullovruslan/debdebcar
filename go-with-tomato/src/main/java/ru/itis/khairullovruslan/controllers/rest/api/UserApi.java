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
import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

@RequestMapping("/api/users")
@Tag(name = "Пользователи", description = "Endpoints для управления профилем пользователя")
public interface UserApi {
    @Operation(summary = "Редактирование профиля",
            description = "Обновляет информацию профиля текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Профиль успешно обновлен"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован"),
            @ApiResponse(responseCode = "409", description = "Логин уже занят")
    })
    @PutMapping("/edit")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void edit(
            @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Parameter(description = "Данные для обновления профиля") @RequestBody @Valid UserEditDTO userEdit);

    @Operation(summary = "Удаление аккаунта",
            description = "Выполняет мягкое удаление аккаунта текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Аккаунт успешно удален"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован")
    })
    @PostMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails);

    @Operation(summary = "Загрузка фото профиля",
            description = "Загружает новое фото профиля для текущего пользователя")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Фото успешно загружено"),
            @ApiResponse(responseCode = "400", description = "Некорректный формат файла"),
            @ApiResponse(responseCode = "401", description = "Пользователь не аутентифицирован")
    })
    @PostMapping("/edit/upload")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void editPhoto(
            @Parameter(hidden = true) @AuthenticationPrincipal UserDetailsImpl userDetails,
            @Parameter(description = "Файл изображения", 
                      schema = @Schema(type = "string", format = "binary"))
            @RequestParam("image") MultipartFile multipartFile);
}
