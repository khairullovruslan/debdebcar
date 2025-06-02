package ru.itis.khairullovruslan.controllers.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.ReviewDTO;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.ReviewService;
import ru.itis.khairullovruslan.service.TripService;
import ru.itis.khairullovruslan.util.SecurityUtils;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/reviews")
public class ReviewsRestController {
    private final ReviewService reviewService;
    @PostMapping("/create/trip/{tripId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Long create(@PathVariable(name = "tripId") Long tripId,
                       @RequestBody @Valid ReviewDTO reviewDTO,
                       @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return reviewService.save(reviewDTO, tripId, SecurityUtils.getCurrentUserId(userDetails));
    }

}
