package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.itis.khairullovruslan.entity.UserEntity;

import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<UserEntity, Long> {
    @Query("SELECT u FROM UserEntity u " +
            "LEFT JOIN FETCH u.trips t " +
            "LEFT JOIN FETCH t.reviews " +
            "WHERE u.id = :id")
    Optional<UserEntity> findUserWithTripsAndReviews(@Param("id") Long id);

    Optional<UserEntity> findByLogin(String login);
    Optional<UserEntity> findByEmail(String login);


    boolean existsByLogin(String login);

    boolean existsByEmail(String email);
}
