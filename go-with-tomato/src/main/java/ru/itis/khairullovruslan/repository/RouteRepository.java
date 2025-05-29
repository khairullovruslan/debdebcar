package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.UserEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface RouteRepository extends JpaRepository<RouteEntity, Long> {

    @Query("SELECT r FROM RouteEntity r " +
            "JOIN FETCH r.startPoint " +
            "JOIN FETCH r.finishPoint " +
            "LEFT JOIN FETCH r.intermediatePoints ip " +
            "LEFT JOIN FETCH ip.point " +
            "WHERE r.user.id = :userId")
    List<RouteEntity> findByUser_Id(@Param("userId") Long userId);


}