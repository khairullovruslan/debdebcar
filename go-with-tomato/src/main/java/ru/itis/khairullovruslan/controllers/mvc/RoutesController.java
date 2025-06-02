package ru.itis.khairullovruslan.controllers.mvc;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.RouteService;
import ru.itis.khairullovruslan.util.SecurityUtils;


@Controller
@RequiredArgsConstructor
@RequestMapping("/routes")
public class RoutesController {
    private final RouteService routeService;

    @GetMapping
    public String routesByUserId(@RequestParam(name = "page", defaultValue = "1", required = false) Integer page,
                                 @AuthenticationPrincipal UserDetailsImpl userDetails,
                                 Model model) {
        Long currentUserId = SecurityUtils.getCurrentUserId(userDetails);
        model.addAttribute("routeList",
                routeService.getByUserId(currentUserId, page));
        model.addAttribute("page", page);
        model.addAttribute("totalPages", routeService.getAllPages(currentUserId));

        return "routes";
    }

    @GetMapping("/{userId}/create")
    public String createRoute(
            @PathVariable("userId") Long userId, Model model) {
        return "create-route";
    }
}
