package ru.itis.khairullovruslan.controllers.mvc;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.khairullovruslan.dto.ProfileDto;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.UserService;

import java.util.Optional;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;

    @GetMapping
    public String getProfile(@AuthenticationPrincipal UserDetailsImpl userDetails, Model model) {
        if (userDetails == null) {
            return "redirect:/auth/login";
        }
        Long userId = userDetails.getUser().getId();
        Optional<ProfileDto> profileDto = userService.getBaseInfoAndMetadataById(userId);
        
        if (profileDto.isEmpty()) {
            return "redirect:/404";
        }

        model.addAttribute("isOwner", true);
        model.addAttribute("user", profileDto.get().userDTO());
        model.addAttribute("reviews", profileDto.get().reviewDTO());

        return "profile";
    }

} 