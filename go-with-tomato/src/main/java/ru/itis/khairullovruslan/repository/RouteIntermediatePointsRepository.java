package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.itis.khairullovruslan.entity.RouteIntermediatePointsEntity;

@Repository
public interface RouteIntermediatePointsRepository extends JpaRepository<RouteIntermediatePointsEntity,
        RouteIntermediatePointsEntity.RouteIntermediatePointsId> {
}
