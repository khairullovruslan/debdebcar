package ru.itis.khairullovruslan.controllers.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.AuthService;
import ru.itis.khairullovruslan.service.UserService;
import ru.itis.khairullovruslan.util.SecurityUtils;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    private final UserService userService;
    private final AuthService authService;
    private final UserDetailsService userDetailsService;
    @PutMapping("/edit")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void edit(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody @Valid UserEditDTO userEdit) {
        userService.update(SecurityUtils.getCurrentUserId(userDetails), userEdit);
        authService.update(userDetailsService.loadUserByUsername(userEdit.login()));
    }

    @PostMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        userService.softRemove(SecurityUtils.getCurrentUserId(userDetails));
    }

    @PostMapping("/edit/upload")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editPhoto(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestParam("image") MultipartFile multipartFile) {
        userService.updatePhoto(SecurityUtils.getCurrentUserId(userDetails), multipartFile);

    }
}
