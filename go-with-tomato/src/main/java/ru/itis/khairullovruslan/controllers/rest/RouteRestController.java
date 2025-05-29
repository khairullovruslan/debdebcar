package ru.itis.khairullovruslan.controllers.rest;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.PointDTO;
import ru.itis.khairullovruslan.dto.route.NewRouteResponse;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.service.GraphHopperApiService;
import ru.itis.khairullovruslan.service.RouteService;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/routes")
public class RouteRestController {
    private final GraphHopperApiService graphHopperApiService;
    private final RouteService routeService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody NewRouteResponse routeResponse){
        routeService.save(routeResponse.routeDTO());


    }

    @PostMapping("/graph-hopper")
    @ResponseStatus(HttpStatus.OK)
    public HashMap<String, String> getInfo(@RequestBody NewRouteResponse newRouteResponse) throws URISyntaxException, IOException, InterruptedException {
        System.out.println(newRouteResponse);
        return graphHopperApiService.getInfo(newRouteResponse.routeDTO());
    }

    @GetMapping("/points-search")
    @ResponseStatus(HttpStatus.OK)
    public List<PointDTO> searchPoint(@RequestParam(name = "q")  String query) throws URISyntaxException, IOException, InterruptedException {
        return graphHopperApiService.getPointsByName(query);
    }

}
