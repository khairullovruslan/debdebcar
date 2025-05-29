package ru.itis.khairullovruslan.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.khairullovruslan.service.RouteService;


@Controller
@RequiredArgsConstructor
@RequestMapping("/routes")
public class RoutesController {
    private final RouteService routeService;

    @GetMapping("/{userId}")
    public String routesByUserId(@RequestParam(name = "page", defaultValue = "1", required = false) Integer page,
                                 @PathVariable("userId") Long userId, Model model) {
        model.addAttribute("routeList", routeService.getByUserId(userId));
        model.addAttribute("page", page);
        model.addAttribute("totalPages", 6);

        return "routes";
    }

    @GetMapping("/{userId}/create")
    public String createRoute(
            @PathVariable("userId") Long userId, Model model) {
        return "create-route";
    }
}
