package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.itis.khairullovruslan.entity.TripEntity;

import java.util.Optional;

@Repository
public interface TripRepository extends JpaRepository<TripEntity, Long>, JpaSpecificationExecutor<TripEntity> {

    @Query("SELECT t FROM TripEntity t " +
            "JOIN FETCH t.route r " +
            "JOIN FETCH r.startPoint sp " +
            "JOIN FETCH r.finishPoint fp " +
            "LEFT JOIN FETCH r.intermediatePoints rip " +
            "LEFT JOIN FETCH t.participants p " +
            "LEFT JOIN FETCH t.user u " +
            "LEFT JOIN FETCH t.reviews rev " +
            "WHERE t.id = :id")
    Optional<TripEntity> getByIdAndAllInfo(@Param("id") Long id);

}
