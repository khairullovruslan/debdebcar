package ru.itis.khairullovruslan.repository;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import ru.itis.khairullovruslan.dto.trip.TripFilterRequest;
import ru.itis.khairullovruslan.entity.TripEntity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class TripSpecifications {

    public  Specification<TripEntity> withFilter(TripFilterRequest filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Фильтр по точке отправления (from)
            if (filter.from() != null && !filter.from().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("route").get("startPoint").get("name"), filter.from()));
            }

            // Фильтр по точке назначения (to)
            if (filter.to() != null && !filter.to().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("route").get("finishPoint").get("name"), filter.to()));
            }

            // Фильтр по дате
            if (filter.date() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("tripDateTime"), filter.date()));
            }

            // Фильтр по логину организатора
            if (filter.organizer() != null && !filter.organizer().isEmpty()) {
                predicates.add(criteriaBuilder.equal(root.get("user").get("login"), filter.organizer()));
            }

            // Фильтр по минимальному количеству свободных мест
            if (filter.count() != null && filter.count() > 0) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("availableSeats"), filter.count()));
            }

            // Фильтр по статусу поездки
            if (filter.status() != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), filter.status().name()));
            }
            System.out.println("spec : " + Arrays.toString(predicates.toArray(new Predicate[0])));


            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}