package ru.itis.khairullovruslan.service;

import ru.itis.khairullovruslan.dto.route.PointDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;


public interface GraphHopperApiService {

    List<PointDTO> getPointsByName(String name) throws URISyntaxException, IOException, InterruptedException;

    HashMap<String, String> getInfo(RouteDTO routeDTO) throws URISyntaxException, IOException, InterruptedException;
}
