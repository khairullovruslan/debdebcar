package ru.itis.khairullovruslan.controllers;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.dto.trip.TripFilterRequest;
import ru.itis.khairullovruslan.service.TripService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/trips")
public class TripsController {
    private static final Logger log = LoggerFactory.getLogger(TripsController.class);
    private final TripService tripService;

    @GetMapping
    public String getTripsList(@RequestParam(name = "from", required = false) String from,
                               @RequestParam(name = "to", required = false) String to,
                               @RequestParam(name = "date", required = false) LocalDate date,
                               @RequestParam(name = "count", required = false) Integer count,
                               @RequestParam(name = "organizer", required = false) String organizer,
                               @RequestParam(name = "int", required = false, defaultValue = "10") int limit,
                               @RequestParam(name = "page", required = false, defaultValue = "1") int page,
                               Model model) {
        log.info("Вывод всех поездок по фильтру");
        TripFilterRequest filter = TripFilterRequest
                .builder()
                .to(to)
                .count(count)
                .organizer(organizer)
                .date(date)
                .from(from)
                .limit(limit)
                .page(page)
                .build();
        List<TripDTO> tripList = tripService.getByFilter(filter);
        int totalPages = tripService.getAllPages(limit);
        System.out.println(tripList);
        model.addAttribute("tripList", tripList);
        model.addAttribute("page", page);
        model.addAttribute("totalPages", totalPages);
        return "trips";


    }


    @GetMapping("/{tripId}")
    public String getTrip(@PathVariable("tripId") Long tripId,
                          Model model) {
        TripDTO tripDTO = tripService.getById(tripId);
        System.out.println(tripDTO);
        model.addAttribute("trip", tripDTO);
        //todo поменять
        model.addAttribute("chosen", false);
        model.addAttribute("owner", true);

        return "trip";


    }

    @GetMapping("/create/{routeId}")
    public String createTrip(@PathVariable(name = "routeId") Long routeId,
                             Model model) {
        model.addAttribute("routeId", routeId);
        return "create-trip";


    }


}