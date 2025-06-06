package ru.itis.khairullovruslan.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import ru.itis.khairullovruslan.service.RouteService;
import ru.itis.khairullovruslan.util.mapper.PointMapper;
import ru.itis.khairullovruslan.util.mapper.RouteMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {
    private static final Logger log = LoggerFactory.getLogger(RouteServiceImpl.class);

    private final RouteRepository routeRepository;
    private final RouteMapper routeMapper;
    private final UserRepository userRepository;
    private final PointMapper pointMapper;
    private final PointRepository pointRepository;

    private static final int DEFAULT_PAGE_SIZE = 10;

    @Transactional
    public List<RouteDTO> getByUserId(Long userId, int page) {
        log.info("Получение маршрутов пользователя с ID: {}, страница: {}", userId, page);
        try {
            Pageable pageable = PageRequest.of(page - 1, DEFAULT_PAGE_SIZE);
            Page<RouteEntity> routePage = routeRepository.findByUser_Id(userId, pageable);
            List<RouteDTO> routes = routePage.map(routeMapper::toResponse).getContent();
            log.info("Найдено {} маршрутов для пользователя с ID: {}", routes.size(), userId);
            return routes;
        } catch (Exception e) {
            log.error("Ошибка при получении маршрутов пользователя с ID: {}", userId, e);
            throw e;
        }
    }

    @Transactional
    public int getAllPages(Long userId) {
        log.info("Подсчет общего количества страниц маршрутов для пользователя с ID: {}", userId);
        try {
            long totalRoutes = routeRepository.count();
            int pages = (int) Math.ceil((double) totalRoutes / DEFAULT_PAGE_SIZE);
            log.info("Всего страниц маршрутов: {} для пользователя с ID: {}", pages, userId);
            return pages;
        } catch (Exception e) {
            log.error("Ошибка при подсчете страниц маршрутов для пользователя с ID: {}", userId, e);
            throw e;
        }
    }

    @Transactional
    public void save(Long currentUserId, RouteDTO routeDTO) {
        log.info("Сохранение нового маршрута для пользователя с ID: {}", currentUserId);
        try {
            log.debug("Обработка начальной и конечной точек маршрута");
            PointEntity startPoint = findOrCreatePoint(pointMapper.toEntity(routeDTO.getStart()));
            PointEntity endPoint = findOrCreatePoint(pointMapper.toEntity(routeDTO.getFinish()));

            UserEntity user = userRepository.findById(currentUserId)
                    .orElseThrow(() -> new UserNotFoundException("user with id - %s not found".formatted(currentUserId)));

            RouteEntity routeEntity = new RouteEntity();
            routeEntity.setUser(user);
            routeEntity.setStartPoint(startPoint);
            routeEntity.setFinishPoint(endPoint);
            routeEntity.setDistance(BigDecimal.valueOf(routeDTO.getDistance()));

            log.debug("Сохранение основной информации маршрута");
            RouteEntity savedRoute = routeRepository.save(routeEntity);

            savedRoute.clearIntermediatePoints();
            routeRepository.save(savedRoute);

            if (routeDTO.getOthers() != null && !routeDTO.getOthers().isEmpty()) {
                log.debug("Обработка промежуточных точек маршрута. Количество точек: {}", routeDTO.getOthers().size());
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
            log.info("Маршрут успешно сохранен с ID: {}", savedRoute.getId());
        } catch (Exception e) {
            log.error("Ошибка при сохранении маршрута для пользователя с ID: {}", currentUserId, e);
            throw e;
        }
    }

    private PointEntity findOrCreatePoint(PointEntity dtoPoint) {
        log.debug("Поиск или создание точки с координатами: lat={}, lng={}", dtoPoint.getLat(), dtoPoint.getLng());
        try {
            Optional<PointEntity> existingPoint = pointRepository.findByLatAndLng(dtoPoint.getLat(), dtoPoint.getLng());
            if (existingPoint.isPresent()) {
                log.debug("Найдена существующая точка с ID: {}", existingPoint.get().getId());
                return existingPoint.get();
            } else {
                PointEntity savedPoint = pointRepository.save(dtoPoint);
                log.debug("Создана новая точка с ID: {}", savedPoint.getId());
                return savedPoint;
            }
        } catch (Exception e) {
            log.error("Ошибка при поиске/создании точки с координатами: lat={}, lng={}",
                    dtoPoint.getLat(), dtoPoint.getLng(), e);
            throw e;
        }
    }

    public Optional<RouteEntity> getById(Long routeId) {
        log.info("Получение маршрута по ID: {}", routeId);
        try {
            Optional<RouteEntity> route = routeRepository.findById(routeId);
            if (route.isPresent()) {
                log.info("Маршрут с ID: {} найден", routeId);
            } else {
                log.warn("Маршрут с ID: {} не найден", routeId);
            }
            return route;
        } catch (Exception e) {
            log.error("Ошибка при получении маршрута с ID: {}", routeId, e);
            throw e;
        }
    }
}
