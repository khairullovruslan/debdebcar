package ru.itis.khairullovruslan.controllers.mvc;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.util.SecurityUtils;

@Controller
@RequiredArgsConstructor
public class ChatController {
    private final SecurityUtils securityUtils;

    @GetMapping("/client-chat")
    public String clientChat(@AuthenticationPrincipal UserDetailsImpl userDetails, Model model) {
        model.addAttribute("clientId", securityUtils.getCurrentUserId(userDetails));
        model.addAttribute("username", userDetails.getUsername());
        return "client-chat";
    }

    @GetMapping("/moderator-panel")
    public String moderatorPanel(@AuthenticationPrincipal UserDetailsImpl userDetails, Model model) {
        model.addAttribute("moderatorId", securityUtils.getCurrentUserId(userDetails));
        model.addAttribute("username", userDetails.getUsername());
        return "moderator-panel";
    }
} 