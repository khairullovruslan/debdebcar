package ru.itis.khairullovruslan.entity;


import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "trip_participants")
public class TripParticipantsEntity {

    @EmbeddedId
    private TripParticipantsId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tripId")
    @JoinColumn(name = "trip_id", nullable = false)
    private TripEntity trip;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Embeddable
    public static class TripParticipantsId implements Serializable {
        @Column(name = "trip_id", nullable = false)
        private Long tripId;

        @Column(name = "user_id", nullable = false)
        private Long userId;

    }
}