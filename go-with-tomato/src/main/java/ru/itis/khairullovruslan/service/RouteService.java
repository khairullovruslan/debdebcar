package ru.itis.khairullovruslan.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.dto.PointDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.entity.PointEntity;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.RouteIntermediatePointsEntity;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.PointRepository;
import ru.itis.khairullovruslan.repository.RouteIntermediatePointsRepository;
import ru.itis.khairullovruslan.repository.RouteRepository;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.mapper.PointMapper;
import ru.itis.khairullovruslan.util.mapper.RouteMapper;

import java.math.BigDecimal;
import java.util.ArrayList;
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
    private final RouteIntermediatePointsRepository routeIntermediatePointsRepository;

    @Transactional
    public List<RouteDTO> getByUserId(Long userId){
        return routeRepository.findByUser_Id(userId).stream()
                .map(routeMapper::toResponse).toList();
    }

    @Transactional
    public void save(RouteDTO routeDTO) {
        PointEntity startPoint = findOrCreatePoint(pointMapper.toEntity(routeDTO.getStart()));

        PointEntity endPoint = findOrCreatePoint(pointMapper.toEntity(routeDTO.getFinish()));

        //todo убрать хардкод
        UserEntity user = userRepository.findById(100000L)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        RouteEntity routeEntity = new RouteEntity();
        routeEntity.setUser(user);
        routeEntity.setStartPoint(startPoint);
        routeEntity.setFinishPoint(endPoint);
        routeEntity.setDistance(BigDecimal.valueOf(routeDTO.getDistance()));

        RouteEntity route = routeRepository.save(routeEntity);

        if (routeDTO.getOthers() != null && !routeDTO.getOthers().isEmpty()) {
            List<RouteIntermediatePointsEntity> intermediatePoints = new ArrayList<>();

            for (int i = 0; i < routeDTO.getOthers().size(); i++) {
                PointDTO dto = routeDTO.getOthers().get(i);
                PointEntity point = findOrCreatePoint(pointMapper.toEntity(dto));
                RouteIntermediatePointsEntity.RouteIntermediatePointsId id =
                        new RouteIntermediatePointsEntity.RouteIntermediatePointsId();
                id.setRouteId(route.getId());
                id.setPointId(point.getId());

                RouteIntermediatePointsEntity entity = new RouteIntermediatePointsEntity();
                entity.setId(id);
                entity.setPoint(point);
                entity.setSequence(i + 1);
                intermediatePoints.add(entity);
            }

            routeIntermediatePointsRepository.saveAll(intermediatePoints);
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
