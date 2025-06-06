package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.controllers.rest.api.TripsApi;
import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.TripService;
import ru.itis.khairullovruslan.util.SecurityUtils;

@RestController
@RequiredArgsConstructor
public class TripsRestController implements TripsApi {
    private static final Logger log = LoggerFactory.getLogger(TripsRestController.class);
    
    private final TripService tripService;

    @Override
    public Long create(Long routeId,
                       TripDTO tripDTO,
                       UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на создание поездки по маршруту с ID: {} от пользователя с ID: {}", routeId, userId);
        try {
            Long tripId = tripService.save(tripDTO, routeId, userId);
            log.info("Поездка успешно создана с ID: {}", tripId);
            return tripId;
        } catch (Exception e) {
            log.error("Ошибка при создании поездки для маршрута с ID: {} от пользователя с ID: {}", routeId, userId, e);
            throw e;
        }
    }

    @Override
    public void bookPlace(Long tripId,
                          UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на бронирование места в поездке с ID: {} от пользователя с ID: {}", tripId, userId);
        try {
            tripService.bookAPlace(tripId, userId);
            log.info("Место в поездке с ID: {} успешно забронировано пользователем с ID: {}", tripId, userId);
        } catch (Exception e) {
            log.error("Ошибка при бронировании места в поездке с ID: {} пользователем с ID: {}", tripId, userId, e);
            throw e;
        }
    }

    @Override
    public void cancelBooking(Long tripId,
                              UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на отмену бронирования в поездке с ID: {} от пользователя с ID: {}", tripId, userId);
        try {
            tripService.cancelBooking(tripId, userId);
            log.info("Бронирование в поездке с ID: {} успешно отменено пользователем с ID: {}", tripId, userId);
        } catch (Exception e) {
            log.error("Ошибка при отмене бронирования в поездке с ID: {} пользователем с ID: {}", tripId, userId, e);
            throw e;
        }
    }

    @Override
    public void cancelTrip(Long tripId,
                           UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на отмену поездки с ID: {} от владельца с ID: {}", tripId, userId);
        try {
            tripService.cancelTrip(tripId, userId);
            log.info("Поездка с ID: {} успешно отменена владельцем с ID: {}", tripId, userId);
        } catch (Exception e) {
            log.error("Ошибка при отмене поездки с ID: {} владельцем с ID: {}", tripId, userId, e);
            throw e;
        }
    }
}
