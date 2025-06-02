package ru.itis.khairullovruslan.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.dto.route.PointDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.entity.PointEntity;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.RouteIntermediatePointsEntity;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.UserNotFoundException;
import ru.itis.khairullovruslan.repository.PointRepository;
import ru.itis.khairullovruslan.repository.RouteRepository;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.mapper.PointMapper;
import ru.itis.khairullovruslan.util.mapper.RouteMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RouteService {
    private final RouteRepository routeRepository;
    private final RouteMapper routeMapper;
    private final UserRepository userRepository;
    private final PointMapper pointMapper;
    private final PointRepository pointRepository;

    private static final int DEFAULT_PAGE_SIZE = 10;

    @Transactional
    public List<RouteDTO> getByUserId(Long userId, int page) {
        Pageable pageable = PageRequest.of(page - 1, DEFAULT_PAGE_SIZE);
        Page<RouteEntity> routePage = routeRepository.findByUser_Id(userId, pageable);
        return routePage.map(routeMapper::toResponse).getContent();
    }

    @Transactional
    public int getAllPages(Long userId) {
        long totalRoutes = routeRepository.count();
        return (int) Math.ceil((double) totalRoutes / DEFAULT_PAGE_SIZE);
    }

    @Transactional
    public void save(Long currentUserId, RouteDTO routeDTO) {
        PointEntity startPoint = findOrCreatePoint(pointMapper.toEntity(routeDTO.getStart()));
        PointEntity endPoint = findOrCreatePoint(pointMapper.toEntity(routeDTO.getFinish()));

        UserEntity user = userRepository.findById(currentUserId)
                .orElseThrow(() -> new UserNotFoundException("user with id - %s not found".formatted(currentUserId)));

        RouteEntity routeEntity = new RouteEntity();
        routeEntity.setUser(user);
        routeEntity.setStartPoint(startPoint);
        routeEntity.setFinishPoint(endPoint);
        routeEntity.setDistance(BigDecimal.valueOf(routeDTO.getDistance()));

        RouteEntity savedRoute = routeRepository.save(routeEntity);

        savedRoute.clearIntermediatePoints();
        routeRepository.save(savedRoute);

        if (routeDTO.getOthers() != null && !routeDTO.getOthers().isEmpty()) {
            for (int i = 0; i < routeDTO.getOthers().size(); i++) {
                PointDTO dto = routeDTO.getOthers().get(i);
                PointEntity point = findOrCreatePoint(pointMapper.toEntity(dto));

                RouteIntermediatePointsEntity entity = new RouteIntermediatePointsEntity();
                entity.setSequence(i + 1);
                entity.setPoint(point);
                entity.setRoute(savedRoute);

                savedRoute.addIntermediatePoint(entity);
            }

            routeRepository.save(savedRoute);
        }
    }

    private PointEntity findOrCreatePoint(PointEntity dtoPoint) {
        Optional<PointEntity> existingPoint = pointRepository.findByLatAndLng(dtoPoint.getLat(), dtoPoint.getLng());
        return existingPoint.orElseGet(() -> pointRepository.save(dtoPoint));
    }

    public Optional<RouteEntity> getById(Long routeId) {
        return routeRepository.findById(routeId);
    }
}
