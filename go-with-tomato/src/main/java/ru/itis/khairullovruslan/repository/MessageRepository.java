package ru.itis.khairullovruslan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.itis.khairullovruslan.entity.MessageEntity;

import java.util.List;
import java.util.Set;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
    @Query("SELECT m FROM MessageEntity m LEFT JOIN FETCH m.sender WHERE m.clientId = :clientId ORDER BY m.time ASC")
    List<MessageEntity> findByClientIdOrderByTimeAsc(@Param("clientId") Long clientId);

    @Query("SELECT DISTINCT m.sender.id FROM MessageEntity m WHERE m.role = :role")
    Set<Long> findDistinctSenderIdWithMessagesByRole(@Param("role") String role);

}
