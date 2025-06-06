package ru.itis.khairullovruslan.service.impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.config.property.GraphHopperApiProperties;
import ru.itis.khairullovruslan.dto.route.GeoResponse;
import ru.itis.khairullovruslan.dto.route.GraphInfoResponse;
import ru.itis.khairullovruslan.dto.route.PointDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.service.GraphHopperApiService;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;


@Service
@RequiredArgsConstructor
public class GraphHopperApiServiceImpl implements GraphHopperApiService {
    private static final Logger log = LoggerFactory.getLogger(GraphHopperApiServiceImpl.class);

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final GraphHopperApiProperties graphHopperApiProperties;
    private static final String HTTP_REQUEST_GET_COORD_POINT_BY_NAME = "https://graphhopper.com/api/1/geocode?q=%s&locale=ru&key=%s";
    private static final String HTTP_REQUEST_GET_ROUTE_INFO_BY_COORDS = "https://graphhopper.com/api/1/route?profile=car&locale=ru&points_encoded=false&key=%s&";


    public List<PointDTO> getPointsByName(String name) throws URISyntaxException, IOException, InterruptedException {
        log.info("Поиск точек по названию: {}", name);
        try {
            HttpResponse<String> response = httpSender(String.format(HTTP_REQUEST_GET_COORD_POINT_BY_NAME, name,
                    graphHopperApiProperties.getKey()));
            if (response.statusCode() == 200) {
                GeoResponse geoResponse = objectMapper.readValue(response.body(), new TypeReference<>() {
                });
                log.info("Найдено {} точек по запросу: {}", geoResponse.pointDTOList().size(), name);
                return geoResponse.pointDTOList();
            }
            log.error("Ошибка при получении точек. Код ответа: {}", response.statusCode());
            throw new RuntimeException("Ошибка при получение информации маршрута");
        } catch (Exception e) {
            log.error("Ошибка при поиске точек по названию: {}", name, e);
            throw e;
        }
    }

    public HashMap<String, String> getInfo(RouteDTO routeDTO) throws URISyntaxException, IOException, InterruptedException {
        log.info("Получение информации о маршруте");
        try {
            String url = String.format(HTTP_REQUEST_GET_ROUTE_INFO_BY_COORDS, graphHopperApiProperties.getKey());
            StringJoiner stringJoiner = convertRouteToUrl(routeDTO);

            log.debug("Отправка запроса к GraphHopper API");
            HttpResponse<String> response = httpSender("%s%s".formatted(url, stringJoiner));
            GraphInfoResponse graphInfoResponse = objectMapper.readValue(response.body(), new TypeReference<>() {
            });

            String time = convertMillisToHHMMSS(graphInfoResponse.getPaths().getFirst().getTime());
            String distance = String.valueOf(Math.round(graphInfoResponse.getPaths().getFirst().getDistance() / 1000));

            log.info("Получена информация о маршруте: время - {}, расстояние - {} км", time, distance);
            return new HashMap<>(Map.of("time", time, "distance", distance));
        } catch (Exception e) {
            log.error("Ошибка при получении информации о маршруте", e);
            throw e;
        }
    }

    private HttpResponse<String> httpSender(String uri) throws URISyntaxException, IOException, InterruptedException {
        log.debug("Отправка HTTP запроса к: {}", uri);
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(new URI(uri))
                    .GET()
                    .build();
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            log.debug("Получен ответ с кодом: {}", response.statusCode());
            return response;
        } catch (Exception e) {
            log.error("Ошибка при отправке HTTP запроса к: {}", uri, e);
            throw e;
        }
    }

    private StringJoiner convertRouteToUrl(RouteDTO routeDTO) {
        log.debug("Конвертация маршрута в URL параметры");
        StringJoiner stringJoiner = new StringJoiner("&");
        String pointTemplate = "point=%s,%s";

        stringJoiner.add(String.format(pointTemplate, routeDTO.getStart().getCoordPoint().getLat(),
                routeDTO.getStart().getCoordPoint().getLng()));

        for (PointDTO point : routeDTO.getOthers()) {
            stringJoiner.add(String.format(pointTemplate, point.getCoordPoint().getLat(), point.getCoordPoint().getLng()));
        }

        stringJoiner.add(String.format(pointTemplate, routeDTO.getFinish().getCoordPoint().getLat(),
                routeDTO.getFinish().getCoordPoint().getLng()));

        log.debug("URL параметры маршрута сформированы");
        return stringJoiner;
    }

    private String convertMillisToHHMMSS(long millis) {
        long seconds = millis / 1000;
        long hours = seconds / 3600;
        seconds %= 3600;
        long minutes = seconds / 60;
        seconds %= 60;

        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
