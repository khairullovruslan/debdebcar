package ru.itis.khairullovruslan.controllers.rest;

import lombok.AllArgsConstructor;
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
    private final GraphHopperApiService graphHopperApiService;
    private final RouteService routeService;

    @Override
    public void create(NewRouteResponse routeResponse,
                       UserDetailsImpl userDetails
    ) {
        routeService.save(SecurityUtils.getCurrentUserId(userDetails), routeResponse.routeDTO());


    }

    @Override
    public HashMap<String, String> getInfo(NewRouteResponse newRouteResponse)
            throws URISyntaxException, IOException, InterruptedException {
        return graphHopperApiService.getInfo(newRouteResponse.routeDTO());
    }

    @Override
    public List<PointDTO> searchPoint(String query)
            throws URISyntaxException, IOException, InterruptedException {
        return graphHopperApiService.getPointsByName(query);
    }

}
