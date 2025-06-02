package ru.itis.khairullovruslan.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@ToString(exclude = {"user", "intermediatePoints"})
@Table(name = "route")
public class RouteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "route_sequence")
    @SequenceGenerator(name = "route_sequence", sequenceName = "route_sequence", allocationSize = 1)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "start_point_id", nullable = false)
    private PointEntity startPoint;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finish_point_id", nullable = false)
    private PointEntity finishPoint;

    @Column(name = "distance", precision = 10, scale = 2)
    private BigDecimal distance;

    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RouteIntermediatePointsEntity> intermediatePoints = new ArrayList<>();

    public void addIntermediatePoint(RouteIntermediatePointsEntity point) {
        intermediatePoints.add(point);
        point.setRoute(this);
    }

    public void removeIntermediatePoint(RouteIntermediatePointsEntity point) {
        intermediatePoints.remove(point);
        point.setRoute(null);
    }

    public void clearIntermediatePoints() {
        intermediatePoints.forEach(point -> point.setRoute(null));
        intermediatePoints.clear();
    }
}