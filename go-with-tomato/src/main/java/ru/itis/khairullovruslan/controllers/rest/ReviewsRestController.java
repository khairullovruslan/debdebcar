package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Logger log = LoggerFactory.getLogger(ReviewsRestController.class);

    private final ReviewService reviewService;

    @Override
    @ResponseStatus(HttpStatus.CREATED)
    public Long create(Long tripId,
                       ReviewDTO reviewDTO,
                       UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на создание отзыва для поездки с ID: {} от пользователя с ID: {}", tripId, userId);
        try {
            Long reviewId = reviewService.save(reviewDTO, tripId, userId);
            log.info("Отзыв успешно создан с ID: {} для поездки с ID: {}", reviewId, tripId);
            return reviewId;
        } catch (Exception e) {
            log.error("Ошибка при создании отзыва для поездки с ID: {} от пользователя с ID: {}", tripId, userId, e);
            throw e;
        }
    }

}
