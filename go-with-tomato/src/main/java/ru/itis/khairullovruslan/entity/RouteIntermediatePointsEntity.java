package ru.itis.khairullovruslan.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

@Entity
@Data
@ToString(exclude = {"route"})
@Table(name = "route_intermediate_points")
public class RouteIntermediatePointsEntity {

    @EmbeddedId
    private RouteIntermediatePointsId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("routeId")
    @JoinColumn(name = "route_id", nullable = false)
    private RouteEntity route;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("pointId")
    @JoinColumn(name = "point_id", nullable = false)
    private PointEntity point;

    @Column(name = "sequence", nullable = false)
    private Integer sequence;

    @Data
    @Embeddable
    public static class RouteIntermediatePointsId implements Serializable {
        @Column(name = "route_id", nullable = false)
        private Long routeId;

        @Column(name = "point_id", nullable = false)
        private Long pointId;


    }
}