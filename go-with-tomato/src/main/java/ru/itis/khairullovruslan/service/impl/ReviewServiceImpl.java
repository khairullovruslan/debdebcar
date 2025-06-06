package ru.itis.khairullovruslan.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.khairullovruslan.dto.ReviewDTO;
import ru.itis.khairullovruslan.entity.ReviewEntity;
import ru.itis.khairullovruslan.entity.TripEntity;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.ReviewAlreadyLeftException;
import ru.itis.khairullovruslan.exception.TripNotFoundException;
import ru.itis.khairullovruslan.exception.UserNotFoundException;
import ru.itis.khairullovruslan.repository.ReviewRepository;
import ru.itis.khairullovruslan.repository.TripRepository;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.service.ReviewService;
import ru.itis.khairullovruslan.util.mapper.ReviewMapper;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {
    private final ReviewMapper reviewMapper;
    private final UserRepository userRepository;
    private final TripRepository tripRepository;
    private final ReviewRepository reviewRepository;

    public boolean existsByUserIdAndTripId(long userId, long tripId) {
        return reviewRepository.existsByUser_IdAndTrip_Id(userId, tripId);
    }

    @Transactional
    public Long save(ReviewDTO reviewDTO, Long tripId, Long currentUserId) {
        if (reviewRepository.existsByUser_IdAndTrip_Id(currentUserId, tripId)) {
            throw new ReviewAlreadyLeftException();
        }
        ReviewEntity reviewEntity = reviewMapper.toEntity(reviewDTO);
        Optional<TripEntity> trip = tripRepository.findById(tripId);
        if (trip.isEmpty()) {
            throw new TripNotFoundException("trip with id - %s not found".formatted(tripId));
        }
        reviewEntity.setTrip(trip.get());

        Optional<UserEntity> user = userRepository.findById(currentUserId);
        if (user.isEmpty()) {
            throw new UserNotFoundException("user with id - %s not found".formatted(currentUserId));
        }
        reviewEntity.setUser(user.get());
        return reviewRepository.save(reviewEntity).getId();
    }

}
