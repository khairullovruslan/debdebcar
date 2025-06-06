package ru.itis.khairullovruslan.service;

import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.entity.RouteEntity;

import java.util.List;
import java.util.Optional;

public interface RouteService {
    List<RouteDTO> getByUserId(Long userId, int page);

    int getAllPages(Long userId);

    void save(Long currentUserId, RouteDTO routeDTO);

    Optional<RouteEntity> getById(Long routeId);
}
