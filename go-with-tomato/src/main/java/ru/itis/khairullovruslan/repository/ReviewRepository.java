package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.khairullovruslan.entity.ReviewEntity;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {

    boolean existsByUser_IdAndTrip_Id(Long userId, Long tripId);
}
