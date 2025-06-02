package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.controllers.rest.api.TripsApi;
import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.TripService;
import ru.itis.khairullovruslan.util.SecurityUtils;

@RestController
@RequiredArgsConstructor
public class TripsRestController implements TripsApi {
    private final TripService tripService;

    @Override
    public Long create(Long routeId,
                       TripDTO tripDTO,
                       UserDetailsImpl userDetails) {
        return tripService.save(tripDTO, routeId, SecurityUtils.getCurrentUserId(userDetails));
    }

    @Override
    public void bookPlace(Long tripId,
                          UserDetailsImpl userDetails) {
        tripService.bookAPlace(tripId, SecurityUtils.getCurrentUserId(userDetails));
    }

    @Override
    public void cancelBooking(Long tripId,
                              UserDetailsImpl userDetails) {
        tripService.cancelBooking(tripId, SecurityUtils.getCurrentUserId(userDetails));
    }

    @Override
    public void cancelTrip(Long tripId,
                           UserDetailsImpl userDetails) {
        tripService.cancelTrip(tripId, SecurityUtils.getCurrentUserId(userDetails));
    }
}
