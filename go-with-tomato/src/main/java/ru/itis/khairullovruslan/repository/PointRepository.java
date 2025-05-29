package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.itis.khairullovruslan.entity.PointEntity;

import java.util.Optional;

@Repository
public interface PointRepository extends JpaRepository<PointEntity, Long> {

    Optional<PointEntity> findByLatAndLng(Double lat, Double lng);
}
