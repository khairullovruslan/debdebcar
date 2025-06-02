package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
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
    private final UserService userService;
    private final AuthService authService;
    private final UserDetailsService userDetailsService;

    @Override
    public void edit(
            UserDetailsImpl userDetails,
            UserEditDTO userEdit) {
        userService.update(SecurityUtils.getCurrentUserId(userDetails), userEdit);
        authService.update(userDetailsService.loadUserByUsername(userEdit.login()));
    }

    @Override
    public void delete(UserDetailsImpl userDetails) {
        userService.softRemove(SecurityUtils.getCurrentUserId(userDetails));
    }

    @Override
    public void editPhoto(
            UserDetailsImpl userDetails,
            MultipartFile multipartFile) {
        userService.updatePhoto(SecurityUtils.getCurrentUserId(userDetails), multipartFile);

    }
}
