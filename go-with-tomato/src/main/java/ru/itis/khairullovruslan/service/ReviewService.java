package ru.itis.khairullovruslan.service;

import ru.itis.khairullovruslan.dto.ReviewDTO;

public interface ReviewService {
    boolean existsByUserIdAndTripId(long userId, long tripId);

    Long save(ReviewDTO reviewDTO, Long tripId, Long currentUserId);

}
