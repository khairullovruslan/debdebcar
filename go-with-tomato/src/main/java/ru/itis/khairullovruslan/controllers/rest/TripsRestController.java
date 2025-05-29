package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.service.TripService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/trips")
public class TripsRestController {
    private final TripService tripService;
    @PostMapping("/{routeId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@PathVariable(name = "routeId") Long routeId,
                       @RequestBody TripDTO tripDTO) {
        System.out.println("привет");
        tripService.save(tripDTO, routeId);
    }
}
