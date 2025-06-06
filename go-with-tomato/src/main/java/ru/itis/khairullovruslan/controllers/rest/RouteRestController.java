package ru.itis.khairullovruslan.controllers.rest;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RestController;
import ru.itis.khairullovruslan.controllers.rest.api.RouteApi;
import ru.itis.khairullovruslan.dto.route.PointDTO;
import ru.itis.khairullovruslan.dto.route.NewRouteResponse;
import ru.itis.khairullovruslan.security.UserDetailsImpl;
import ru.itis.khairullovruslan.service.GraphHopperApiService;
import ru.itis.khairullovruslan.service.RouteService;
import ru.itis.khairullovruslan.util.SecurityUtils;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;

@RestController
@AllArgsConstructor
public class RouteRestController implements RouteApi {
    private static final Logger log = LoggerFactory.getLogger(RouteRestController.class);

    private final GraphHopperApiService graphHopperApiService;
    private final RouteService routeService;

    @Override
    public void create(NewRouteResponse routeResponse,
                       UserDetailsImpl userDetails) {
        Long userId = SecurityUtils.getCurrentUserId(userDetails);
        log.info("Получен запрос на создание маршрута от пользователя с ID: {}", userId);
        try {
            routeService.save(userId, routeResponse.routeDTO());
            log.info("Маршрут успешно создан пользователем с ID: {}", userId);
        } catch (Exception e) {
            log.error("Ошибка при создании маршрута пользователем с ID: {}", userId, e);
            throw e;
        }
    }

    @Override
    public HashMap<String, String> getInfo(NewRouteResponse newRouteResponse)
            throws URISyntaxException, IOException, InterruptedException {
        log.info("Получен запрос на получение информации о маршруте");
        try {
            HashMap<String, String> info = graphHopperApiService.getInfo(newRouteResponse.routeDTO());
            log.info("Информация о маршруте успешно получена");
            return info;
        } catch (Exception e) {
            log.error("Ошибка при получении информации о маршруте", e);
            throw e;
        }
    }

    @Override
    public List<PointDTO> searchPoint(String query)
            throws URISyntaxException, IOException, InterruptedException {
        log.info("Получен запрос на поиск точек по запросу: {}", query);
        try {
            List<PointDTO> points = graphHopperApiService.getPointsByName(query);
            log.info("Найдено {} точек по запросу: {}", points.size(), query);
            return points;
        } catch (Exception e) {
            log.error("Ошибка при поиске точек по запросу: {}", query, e);
            throw e;
        }
    }
}
