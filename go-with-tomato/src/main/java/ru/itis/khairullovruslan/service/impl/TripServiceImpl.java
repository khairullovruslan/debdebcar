package ru.itis.khairullovruslan.service.impl;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.dto.trip.TripFilterRequest;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.TripEntity;
import ru.itis.khairullovruslan.entity.TripStatus;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.NoAccessException;
import ru.itis.khairullovruslan.exception.RouteNotFoundException;
import ru.itis.khairullovruslan.exception.TripNotFoundException;
import ru.itis.khairullovruslan.exception.UserNotFoundException;
import ru.itis.khairullovruslan.repository.TripRepository;
import ru.itis.khairullovruslan.repository.TripSpecifications;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.service.RouteService;
import ru.itis.khairullovruslan.service.TripService;
import ru.itis.khairullovruslan.util.mapper.TripMapper;
import ru.itis.khairullovruslan.util.mapper.UserMapper;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TripServiceImpl implements TripService {
    private final TripSpecifications tripSpecifications;
    private final TripRepository tripRepository;
    private final TripMapper tripMapper;
    private final RouteService routeService;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final EntityManager entityManager;

    @Transactional
    public List<TripDTO> getByFilter(TripFilterRequest filter) {
        Pageable pageable = PageRequest.of(filter.page() - 1, filter.limit());
        Specification<TripEntity> spec = tripSpecifications.withFilter(filter);

        Page<TripEntity> tripPage = tripRepository.findAll(spec, pageable);
        return tripPage.map(tripMapper::toResponse).stream().toList();
    }

    @Transactional
    public int getAllPages(Integer limit) {
        long totalTrips = tripRepository.count();
        return (int) Math.ceil((double) totalTrips / limit);
    }


    @Transactional
    public Long save(TripDTO tripDTO, Long routeId, Long userId) {
        TripEntity tripEntity = tripMapper.toEntity(tripDTO);
        tripEntity.setStatus(TripStatus.AVAILABLE.name());
        Optional<RouteEntity> route = routeService.getById(routeId);
        if (route.isEmpty()) {
            throw new RouteNotFoundException("route with id - %s not found".formatted(routeId));
        }
        tripEntity.setRoute(route.get());

        Optional<UserEntity> user = userRepository.findById(userId);
        if (user.isEmpty()) {
            throw new UserNotFoundException("user with id - %s not found".formatted(userId));
        }
        tripEntity.setUser(user.get());
        return tripRepository.save(tripEntity).getId();

    }

    @Transactional
    public TripDTO getById(Long tripId) {
        Optional<TripEntity> trip = tripRepository.getByIdAndAllInfo(tripId);
        if (trip.isEmpty()) {
            throw new TripNotFoundException("trip with id - %s not found".formatted(trip));
        }
        TripDTO tripDTO = tripMapper.toResponse(trip.get());
        Set<UserEntity> participants = getParticipants(tripId);
        tripDTO.setParticipants(participants.stream()
                .map(userMapper::toResponseWithMinimalInfo)
                .collect(Collectors.toSet()));
        return tripDTO;
    }

    @Transactional(readOnly = true)
    public Set<UserEntity> getParticipants(Long tripId) {
        return tripRepository.findParticipantsByTripId(tripId);
    }

    @Transactional
    public void bookAPlace(Long tripId, Long currentUserId) {
        UserEntity user = userRepository.findById(currentUserId)
                .orElseThrow(() -> new UserNotFoundException("User with id - %s not found".formatted(currentUserId)));

        TripEntity trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException("Trip with id - %s not found".formatted(tripId)));

        if (trip.getParticipants().contains(user)) {
            throw new IllegalArgumentException("User is already a participant");
        }

        if (trip.getAvailableSeats() <= 0) {
            throw new IllegalArgumentException("No available seats left");
        }

        trip.getParticipants().add(user);
        trip.setAvailableSeats(trip.getAvailableSeats() - 1);
    }

    @Transactional
    public void cancelBooking(Long tripId, Long currentUserId) {
        UserEntity user = userRepository.findById(currentUserId)
                .orElseThrow(() -> new UserNotFoundException("User with id - %s not found".formatted(currentUserId)));

        TripEntity trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new TripNotFoundException("Trip with id - %s not found".formatted(tripId)));

        if (trip.getStatus().equals(TripStatus.COMPLETED.name())) {
            throw new IllegalArgumentException("Нельзя отменить бронь в завершенной поездке");
        }

        if (trip.getStatus().equals(TripStatus.CANCELLED.name())) {
            throw new IllegalArgumentException("Поездка уже отменена");
        }

        Set<UserEntity> participants = getParticipants(tripId);
        if (participants.stream().noneMatch(p -> p.getId().equals(currentUserId))) {
            throw new IllegalArgumentException("Вы не являетесь участником этой поездки");
        }

        entityManager.createNativeQuery("DELETE FROM trip_participants WHERE trip_id = ?1 AND user_id = ?2")
                .setParameter(1, tripId)
                .setParameter(2, currentUserId)
                .executeUpdate();

        trip.setAvailableSeats(trip.getAvailableSeats() + 1);
        tripRepository.save(trip);
    }


    @Transactional
    public void cancelTrip(Long tripId, Long currentUserId) {
        Optional<TripEntity> tripEntity = tripRepository.findByIdWithOwner(tripId);
        if (tripEntity.isEmpty()) {
            throw new TripNotFoundException("trip with id - %s not found".formatted(tripId));
        }
        if (!tripEntity.get().getUser().getId().equals(currentUserId)) {
            throw new NoAccessException("no access to cancel trip");
        }
        tripEntity.get().setStatus(TripStatus.CANCELLED.name());
    }

    @Transactional
    public void checkTripsStatus() {
        tripRepository.updateOldTripsToCompleted();
    }
}
