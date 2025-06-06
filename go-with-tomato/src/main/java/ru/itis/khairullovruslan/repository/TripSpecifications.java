package ru.itis.khairullovruslan.repository;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import ru.itis.khairullovruslan.dto.trip.TripFilterRequest;
import ru.itis.khairullovruslan.entity.TripEntity;

import java.util.ArrayList;
import java.util.List;

@Component
public class TripSpecifications {

    public Specification<TripEntity> withFilter(TripFilterRequest filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.from() != null && !filter.from().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("route").get("startPoint").get("name"), filter.from()));
            }

            if (filter.to() != null && !filter.to().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("route").get("finishPoint").get("name"), filter.to()));
            }

            if (filter.date() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("tripDateTime"), filter.date()));
            }

            if (filter.organizer() != null && !filter.organizer().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("user").get("login"), filter.organizer()));
            }

            if (filter.count() != null && filter.count() > 0) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("availableSeats"), filter.count()));
            }

            if (filter.status() != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), filter.status().name()));
            }


            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}