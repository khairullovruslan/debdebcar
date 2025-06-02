package ru.itis.khairullovruslan.controllers.mvc;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.khairullovruslan.service.TripService;

@Controller
@RequiredArgsConstructor
@RequestMapping("/reviews")
public class ReviewsController {
    private final TripService tripService;

    @GetMapping("/trip/{tripId}")
    public String leaveFeedback(@PathVariable(name = "tripId") Long tripId,
                                Model model) {
        model.addAttribute("trip", tripService.getById(tripId));
        return "review";

    }


}