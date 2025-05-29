package ru.itis.khairullovruslan.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.dto.trip.TripFilterRequest;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.TripEntity;
import ru.itis.khairullovruslan.entity.TripStatus;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.TripRepository;
import ru.itis.khairullovruslan.repository.TripSpecifications;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.util.mapper.TripMapper;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TripService {
    private final TripSpecifications tripSpecifications;
    private final TripRepository tripRepository;
    private final TripMapper tripMapper;
    private final RouteService routeService;
    private final UserRepository userRepository;
    public List<TripDTO> getByFilter(TripFilterRequest filter) {
        Pageable pageable = PageRequest.of(filter.page() - 1, filter.limit());
        Specification<TripEntity> spec = tripSpecifications.withFilter(filter);

        Page<TripEntity> tripPage = tripRepository.findAll(spec, pageable);
        return tripPage.map(tripMapper::toResponse).stream().toList();
    }


    //todo поменять хардкод
    public int getAllPages(Integer limit) {
        return 10;
    }


    @Transactional
    public void save(TripDTO tripDTO, Long routeId) {
        TripEntity tripEntity = tripMapper.toEntity(tripDTO);
        tripEntity.setStatus(TripStatus.AVAILABLE.name());
        Optional<RouteEntity> route = routeService.getById(routeId);
        if (route.isEmpty()){
            throw new RuntimeException("route not found");
        }
        tripEntity.setRoute(route.get());

        //todo поменять хардкод userId
        Optional<UserEntity> user = userRepository.findById(100000L);
        if (user.isEmpty()){
            throw new RuntimeException("route not found");
        }
        tripEntity.setUser(user.get());
        tripRepository.save(tripEntity);
    }

    @Transactional
    public TripDTO getById(Long tripId) {
        Optional<TripEntity> trip = tripRepository.getByIdAndAllInfo(tripId);
        if (trip.isEmpty()){
            throw new RuntimeException("trip not found");
        }
        System.out.println(trip.get());
        return tripMapper.toResponse(trip.get());
    }
}
