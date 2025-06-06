package ru.itis.khairullovruslan.service;

import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.dto.trip.TripFilterRequest;
import ru.itis.khairullovruslan.entity.UserEntity;

import java.util.List;
import java.util.Set;

public interface TripService {
    List<TripDTO> getByFilter(TripFilterRequest filter);

    int getAllPages(Integer limit);

    Long save(TripDTO tripDTO, Long routeId, Long userId);

    TripDTO getById(Long tripId);
    void bookAPlace(Long tripId, Long currentUserId);

    void cancelBooking(Long tripId, Long currentUserId);

    void cancelTrip(Long tripId, Long currentUserId);

    void checkTripsStatus();
}
