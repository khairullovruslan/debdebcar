package ru.itis.khairullovruslan.dto.trip;

import lombok.Builder;
import ru.itis.khairullovruslan.entity.TripStatus;

import java.time.LocalDate;

@Builder
public record TripFilterRequest(
        String from,
        String to,
        LocalDate date,
        Integer count,
        String organizer,
        Integer page,
        Integer limit,
        TripStatus status


) {
}
