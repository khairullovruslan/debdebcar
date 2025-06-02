package ru.itis.khairullovruslan.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.config.property.GraphHopperApiProperties;
import ru.itis.khairullovruslan.dto.route.GeoResponse;
import ru.itis.khairullovruslan.dto.route.GraphInfoResponse;
import ru.itis.khairullovruslan.dto.route.PointDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;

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
public class GraphHopperApiService {
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final GraphHopperApiProperties graphHopperApiProperties;
    private static final String HTTP_REQUEST_GET_COORD_POINT_BY_NAME = "https://graphhopper.com/api/1/geocode?q=%s&locale=ru&key=%s";
    private static final String HTTP_REQUEST_GET_ROUTE_INFO_BY_COORDS = "https://graphhopper.com/api/1/route?profile=car&locale=ru&points_encoded=false&key=%s&";


    public List<PointDTO> getPointsByName(String name) throws URISyntaxException, IOException, InterruptedException {

        HttpResponse<String> response = httpSender(String.format(HTTP_REQUEST_GET_COORD_POINT_BY_NAME, name,
                graphHopperApiProperties.getKey()));
        if (response.statusCode() == 200) {
            GeoResponse geoResponse = objectMapper.readValue(response.body(), new TypeReference<>() {
            });
            return geoResponse.pointDTOList();
        }
        throw new RuntimeException("Ошибка при получение информации маршрута");
    }

    public HashMap<String, String> getInfo(RouteDTO routeDTO) throws URISyntaxException, IOException, InterruptedException {
        String url = String.format(HTTP_REQUEST_GET_ROUTE_INFO_BY_COORDS, graphHopperApiProperties.getKey());

        StringJoiner stringJoiner = convertRouteToUrl(routeDTO);
        HttpResponse<String> response = httpSender("%s%s".formatted(url, stringJoiner));
        GraphInfoResponse graphInfoResponse = objectMapper.readValue(response.body(), new TypeReference<>() {
        });
        System.out.println("получение resp "  + graphInfoResponse);
        return new HashMap<>(Map.of("time", convertMillisToHHMMSS(graphInfoResponse.getPaths().getFirst().getTime()),
                "distance", String.valueOf(Math.round(graphInfoResponse.getPaths().getFirst().getDistance() / 1000))));


    }

    private HttpResponse<String> httpSender(String uri) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(new URI(uri))
                .GET()
                .build();
        return httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
    }


    private StringJoiner convertRouteToUrl(RouteDTO routeDTO) {
        StringJoiner stringJoiner = new StringJoiner("&");
        String pointTemplate = "point=%s,%s";
        stringJoiner.add(String.format(pointTemplate, routeDTO.getStart().getCoordPoint().getLat(),
                routeDTO.getStart().getCoordPoint().getLng()));
        for (PointDTO point : routeDTO.getOthers()) {
            stringJoiner.add(String.format(pointTemplate, point.getCoordPoint().getLat(), point.getCoordPoint().getLng()));
        }
        stringJoiner.add(String.format(pointTemplate, routeDTO.getFinish().getCoordPoint().getLat(),
                routeDTO.getFinish().getCoordPoint().getLng()));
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
