//package ru.itis.khairullovruslan.controllers;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import ru.itis.khairullovruslan.dto.TripDTO;
//
//import java.util.*;
//
//@Controller
//@RequestMapping("/trips")
//public class TripsController {
//    private static final Logger log = LoggerFactory.getLogger(TripsController.class);
//
//    @GetMapping
//    public String getTripsList(@RequestParam(required = false) String from,
//                               @RequestParam(required = false) String to,
//                               @RequestParam(required = false) String date,
//                               @RequestParam(required = false) Integer count,
//                               @RequestParam(required = false) String organizer,
//                               @RequestParam(defaultValue = "1") int page,
//                               Model model){
//        log.info("Вывод всех поездок по фильтру");
////        List<Trip> tripList = getTrips(from, to, date, count, organizer, page);
////        int totalPages = calculateTotalPages();
//        List<TripDTO> tripList = new ArrayList<>();
//        int totalPages = 1;
//
//        model.addAttribute("tripList", tripList);
//        model.addAttribute("page", page);
//        model.addAttribute("totalPages", totalPages);
//        return "trips";
//
//
////        Map<String, String> filter = filterGenerator.generateFilter(req);
////        List<TripDTO> tripList = tripService.findByFilter(filter);
////        log.debug("Размер списка поездок - {}", tripList.size());
////        /*
////        Подстановка форматированного времени
////         */
////        tripList.forEach(trip -> {
////            String formattedDateTime = dateFormatter.format(trip.getTripDateTime());
////            trip.setTripDateTimeFormatted(formattedDateTime);
////        });
//
////        req.setAttribute("tripList", tripList);
////        req.setAttribute("totalPages", tripService.getCountPage(filter));
//
//    }
//
////    @GetMapping("/{tripId}")
////    public String getTrip(@PathVariable UUID tripId){
////        log.info("Вывод страницы поездки по id = {}", tripId);
//
////        TripDTO tripDTO = setFormattedDateTime(tripService.findById(tripId));
////        List<UserDTO> members = tripParticipantsService.findUsersByTripId(tripId);
////        UserDTO user = authService.getUser(req);
////
////        /*
////        Дефолтные значение
////         */
////        req.setAttribute("chosen", false);
////        req.setAttribute("owner", false);
////        req.setAttribute("leaveFeedback", false);
////
////        Optional<UserDTO> userDTO = userService.getByTripId(tripDTO.getId());
////        req.setAttribute("ownerTrip", userDTO.isPresent() ? userDTO.get() : null);
////
////        if (user != null) {
////
////            List<UserDTO> userDTOList = members.stream().filter(u -> u.getLogin().equals(user.getLogin())).toList();
////
////
////            if (!userDTOList.isEmpty()) {
////                req.setAttribute("chosen", true);
////            }
////            if (userDTO.isPresent() && user.getId().equals(userDTO.get().getId())) {
////                req.setAttribute("owner", true);
////            }
////            if (tripDTO.getStatus().equals(TripStatus.completed)) {
////                req.setAttribute("leaveFeedback", !reviewService.leftAReview(tripId, user.getId()));
////            }
////        }
////
////        req.setAttribute("tripInfo", generateTripInfo(tripDTO));
////        req.setAttribute("trip", tripDTO);
////        req.setAttribute("members", members);
////
////        getServletContext().getRequestDispatcher("/WEB-INF/templates/trip.jsp").forward(req, resp);
////
////    }
//}