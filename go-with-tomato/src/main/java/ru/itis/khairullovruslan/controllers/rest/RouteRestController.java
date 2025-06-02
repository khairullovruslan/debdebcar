package ru.itis.khairullovruslan.controllers.rest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.PointDTO;
import ru.itis.khairullovruslan.dto.route.NewRouteResponse;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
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
@RequestMapping("/api/routes")
public class RouteRestController {
    private final GraphHopperApiService graphHopperApiService;
    private final RouteService routeService;
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody @Valid NewRouteResponse routeResponse,
                       @AuthenticationPrincipal UserDetailsImpl userDetails
                       ){
        routeService.save(SecurityUtils.getCurrentUserId(userDetails), routeResponse.routeDTO());


    }

    @PostMapping("/graph-hopper")
    @ResponseStatus(HttpStatus.OK)
    public HashMap<String, String> getInfo(@RequestBody NewRouteResponse newRouteResponse) throws URISyntaxException, IOException, InterruptedException {
        return graphHopperApiService.getInfo(newRouteResponse.routeDTO());
    }

    @GetMapping("/points-search")
    @ResponseStatus(HttpStatus.OK)
    public List<PointDTO> searchPoint(@RequestParam(name = "q")  String query) throws URISyntaxException, IOException, InterruptedException {
        return graphHopperApiService.getPointsByName(query);
    }

}
