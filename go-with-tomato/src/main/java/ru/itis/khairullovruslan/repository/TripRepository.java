package ru.itis.khairullovruslan.repository;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.itis.khairullovruslan.entity.TripEntity;
import ru.itis.khairullovruslan.entity.UserEntity;

import java.util.Optional;
import java.util.Set;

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

    @NotNull
    @EntityGraph(attributePaths = {
            "route",
            "route.startPoint",
            "route.finishPoint",
            "participants",
            "user"
    })
    Page<TripEntity> findAll(@NotNull Specification<TripEntity> spec, @NotNull Pageable pageable);


    @Query(value = "SELECT u.* FROM users u " +
            "JOIN trip_participants tp ON tp.user_id = u.id " +
            "WHERE tp.trip_id = :tripId", nativeQuery = true)
    Set<UserEntity> findParticipantsByTripId(@Param("tripId") Long tripId);

    @Query("SELECT t FROM TripEntity t " +
            "LEFT JOIN FETCH t.user u " +
            "WHERE t.id = :id")
    Optional<TripEntity> findByIdWithOwner(@Param("id") Long tripId);


    @Modifying
    @Query("UPDATE TripEntity t SET t.status = 'COMPLETED' WHERE t.tripDateTime < CURRENT_TIMESTAMP")
    void updateOldTripsToCompleted();
}
