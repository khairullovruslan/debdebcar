package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.controllers.rest.api.UserApi;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.AuthService;
import ru.itis.khairullovruslan.service.UserService;
import ru.itis.khairullovruslan.util.SecurityUtils;

@RestController
@RequiredArgsConstructor
public class UserRestController implements UserApi {
    private static final Logger log = LoggerFactory.getLogger(UserRestController.class);
    
    private final UserService userService;
    private final AuthService authService;
    private final UserDetailsService userDetailsService;

    @Override
    public void edit(
            UserDetailsImpl userDetails,
            UserEditDTO userEdit) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на обновление профиля пользователя с ID: {}", userId);
        try {
            userService.update(userId, userEdit);
            authService.update(userDetailsService.loadUserByUsername(userEdit.login()));
            log.info("Профиль пользователя с ID: {} успешно обновлен", userId);
        } catch (Exception e) {
            log.error("Ошибка при обновлении профиля пользователя с ID: {}", userId, e);
            throw e;
        }
    }

    @Override
    public void delete(UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на удаление пользователя с ID: {}", userId);
        try {
            userService.softRemove(userId);
            log.info("Пользователь с ID: {} успешно удален", userId);
        } catch (Exception e) {
            log.error("Ошибка при удалении пользователя с ID: {}", userId, e);
            throw e;
        }
    }

    @Override
    public void editPhoto(
            UserDetailsImpl userDetails,
            MultipartFile multipartFile) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на обновление фото профиля пользователя с ID: {}", userId);
        try {
            userService.updatePhoto(userId, multipartFile);
            log.info("Фото профиля пользователя с ID: {} успешно обновлено", userId);
        } catch (Exception e) {
            log.error("Ошибка при обновлении фото профиля пользователя с ID: {}", userId, e);
            throw e;
        }
    }
}
