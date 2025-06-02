package ru.itis.khairullovruslan.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

@Entity
@Data
@ToString(exclude = {"route", "point"})
@Table(name = "route_intermediate_points")
public class RouteIntermediatePointsEntity {

    @EmbeddedId
    private RouteIntermediatePointsId id = new RouteIntermediatePointsId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("routeId")
    @JoinColumn(name = "route_id", nullable = false)
    private RouteEntity route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "point_id", insertable = false, updatable = false, nullable = false)
    private PointEntity point;

    @Column(name = "sequence", nullable = false)
    private Integer sequence;

    public void setPoint(PointEntity point) {
        this.point = point;
        if (point != null && point.getId() != null) {
            this.id.setPointId(point.getId());
        }
    }

    public void setRoute(RouteEntity route) {
        this.route = route;
        if (route != null && route.getId() != null) {
            this.id.setRouteId(route.getId());
        }
    }

    @Data
    @Embeddable
    public static class RouteIntermediatePointsId implements Serializable {
        @Column(name = "route_id", nullable = false)
        private Long routeId;

        @Column(name = "point_id", nullable = false)
        private Long pointId;
    }

}