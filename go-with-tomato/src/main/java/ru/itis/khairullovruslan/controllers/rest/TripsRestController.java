package ru.itis.khairullovruslan.controllers.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.TripService;
import ru.itis.khairullovruslan.util.SecurityUtils;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/trips")
public class TripsRestController {
    private final TripService tripService;
    @PostMapping("/{routeId}")
    @ResponseStatus(HttpStatus.CREATED)
    public Long create(@PathVariable(name = "routeId") Long routeId,
                       @RequestBody @Valid TripDTO tripDTO,
                       @AuthenticationPrincipal UserDetailsImpl userDetails) {
        return tripService.save(tripDTO, routeId, SecurityUtils.getCurrentUserId(userDetails));
    }

    @PostMapping("/take/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void bookPlace(@PathVariable(name = "tripId") Long tripId,
                       @AuthenticationPrincipal UserDetailsImpl userDetails) {
        tripService.bookAPlace(tripId, SecurityUtils.getCurrentUserId(userDetails));
    }

    @PostMapping("/cancel/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelBooking(@PathVariable(name = "tripId") Long tripId,
                          @AuthenticationPrincipal UserDetailsImpl userDetails) {
        tripService.cancelBooking(tripId, SecurityUtils.getCurrentUserId(userDetails));
    }

    @PostMapping("/owner/cancel/{tripId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelTrip(@PathVariable(name = "tripId") Long tripId,
                              @AuthenticationPrincipal UserDetailsImpl userDetails) {
        tripService.cancelTrip(tripId, SecurityUtils.getCurrentUserId(userDetails));
    }
}
