package ru.itis.khairullovruslan.controllers.mvc;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.khairullovruslan.dto.user.ProfileDto;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.exception.UserNotFoundException;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.UserService;
import ru.itis.khairullovruslan.util.SecurityUtils;

import java.util.Objects;
import java.util.Optional;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/{userId}")
    public String getById(@AuthenticationPrincipal UserDetailsImpl userDetails, @PathVariable("userId") Long id, Model model) {
        Optional<ProfileDto> profileDto = userService.getBaseInfoAndMetadataById(id);
        if (profileDto.isEmpty()) return "redirect:/404";
        model.addAttribute("isOwner",
                Objects.equals(SecurityUtils.getCurrentUserId(userDetails), profileDto.get().userDTO().getId()));
        model.addAttribute("user", profileDto.get().userDTO());
        model.addAttribute("reviews", profileDto.get().reviewDTO());

        return "profile";
    }

    @GetMapping("/edit")
    public String edit(@AuthenticationPrincipal UserDetailsImpl userDetails, Model model) {
        Optional<UserDTO> user = userService.getById(SecurityUtils.getCurrentUserId(userDetails));
        if (user.isEmpty()) {
            throw new UserNotFoundException("User with id - %s not found"
                    .formatted(SecurityUtils.getCurrentUserId(userDetails)));
        }
        model.addAttribute("user", user.get());
        return "edit";
    }
}
