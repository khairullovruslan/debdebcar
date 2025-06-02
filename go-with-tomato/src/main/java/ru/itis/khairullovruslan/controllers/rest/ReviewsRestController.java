package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.controllers.rest.api.ReviewsApi;
import ru.itis.khairullovruslan.dto.ReviewDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.ReviewService;
import ru.itis.khairullovruslan.util.SecurityUtils;

@RestController
@RequiredArgsConstructor
public class ReviewsRestController implements ReviewsApi {
    private final ReviewService reviewService;

    @Override
    @ResponseStatus(HttpStatus.CREATED)
    public Long create(Long tripId,
                       ReviewDTO reviewDTO,
                       UserDetailsImpl userDetails) {
        return reviewService.save(reviewDTO, tripId, SecurityUtils.getCurrentUserId(userDetails));
    }

}
