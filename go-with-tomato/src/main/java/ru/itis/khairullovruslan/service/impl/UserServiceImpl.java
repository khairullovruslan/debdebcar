package ru.itis.khairullovruslan.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.dto.user.ProfileDto;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.dto.user.UserMetadataRequest;
import ru.itis.khairullovruslan.entity.ReviewEntity;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.UniqueArgumentException;
import ru.itis.khairullovruslan.exception.UserNotFoundException;
import ru.itis.khairullovruslan.repository.UserRepository;
import ru.itis.khairullovruslan.service.MinioService;
import ru.itis.khairullovruslan.service.UserService;
import ru.itis.khairullovruslan.util.mapper.ReviewMapper;
import ru.itis.khairullovruslan.util.mapper.UserMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static ru.itis.khairullovruslan.util.validation.ValidationMessages.User.EMAIL_UNIQUE;
import static ru.itis.khairullovruslan.util.validation.ValidationMessages.User.LOGIN_UNIQUE;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final MinioService minioService;
    private final ReviewMapper reviewMapper;

    public Optional<UserDTO> getById(Long id) {
        log.info("Получение пользователя по ID: {}", id);
        try {
            Optional<UserEntity> user = userRepository.findById(id);
            if (user.isEmpty() || user.get().getDeleted_at() != null) {
                log.warn("Пользователь с ID: {} не найден или удален", id);
                throw new RuntimeException("not found");
            }
            log.info("Пользователь с ID: {} успешно найден", id);
            return user.map(u -> userMapper.toResponse(u, minioService));
        } catch (Exception e) {
            log.error("Ошибка при получении пользователя с ID: {}", id, e);
            throw e;
        }
    }

    @Transactional
    public Optional<ProfileDto> getBaseInfoAndMetadataById(Long id) {
        log.info("Получение профиля и метаданных пользователя по ID: {}", id);
        try {
            Optional<UserEntity> userOpt = userRepository.findUserWithTripsAndReviews(id);

            if (userOpt.isEmpty() || userOpt.get().getDeleted_at() != null) {
                log.warn("Пользователь с ID: {} не найден или удален", id);
                throw new UserNotFoundException("not found");
            }

            UserEntity user = userOpt.get();
            log.debug("Сбор отзывов для пользователя с ID: {}", id);
            List<ReviewEntity> allReviews = user.getCreatedTrips().stream()
                    .flatMap(trip -> trip.getReviews().stream())
                    .collect(Collectors.toList());

            UserMetadataRequest metadata = UserMetadataRequest.builder()
                    .rating(calculateAverageRating(allReviews))
                    .reviewCount(allReviews.size())
                    .tripCount(user.getCreatedTrips().size())
                    .build();

            UserDTO dto = userMapper.toResponse(user, minioService);
            dto.setMetadata(metadata);
            ProfileDto profileDto = ProfileDto
                    .builder()
                    .userDTO(dto)
                    .reviewDTO(allReviews.stream().map(reviewMapper::toResponse).toList())
                    .build();

            log.info("Профиль и метаданные пользователя с ID: {} успешно получены", id);
            return Optional.of(profileDto);
        } catch (Exception e) {
            log.error("Ошибка при получении профиля и метаданных пользователя с ID: {}", id, e);
            throw e;
        }
    }

    public void delete(Long id) {
        log.info("Удаление пользователя с ID: {}", id);
        try {
            userRepository.deleteById(id);
            log.info("Пользователь с ID: {} успешно удален", id);
        } catch (Exception e) {
            log.error("Ошибка при удалении пользователя с ID: {}", id, e);
            throw e;
        }
    }

    @Transactional
    public void update(Long id, UserEditDTO userEdit) {
        log.info("Обновление данных пользователя с ID: {}", id);
        try {
            Optional<UserEntity> user = userRepository.findById(id);
            if (user.isEmpty() || user.get().getDeleted_at() != null) {
                log.warn("Пользователь с ID: {} не найден или удален", id);
                throw new RuntimeException("not found");
            }

            if (!user.get().getLogin().equals(userEdit.login()) &&
                    userRepository.existsByLogin(userEdit.login())) {
                log.warn("Попытка обновления на существующий логин: {}", userEdit.login());
                throw new UniqueArgumentException(LOGIN_UNIQUE);
            }
            if (!user.get().getEmail().equals(userEdit.email()) &&
                    userRepository.existsByEmail(userEdit.email())) {
                log.warn("Попытка обновления на существующий email: {}", userEdit.email());
                throw new UniqueArgumentException(EMAIL_UNIQUE);
            }

            UserEntity updatedUser = user.get();
            updatedUser.setEmail(userEdit.email());
            updatedUser.setLogin(userEdit.login());
            updatedUser.setPhoneNumber(userEdit.phoneNumber());
            userRepository.save(updatedUser);
            log.info("Данные пользователя с ID: {} успешно обновлены", id);
        } catch (Exception e) {
            log.error("Ошибка при обновлении данных пользователя с ID: {}", id, e);
            throw e;
        }
    }

    @Transactional
    public void updatePhoto(Long id, MultipartFile multipartFile) {
        log.info("Обновление фото пользователя с ID: {}", id);
        try {
            Optional<UserEntity> user = userRepository.findById(id);
            if (user.isEmpty() || user.get().getDeleted_at() != null) {
                log.warn("Пользователь с ID: {} не найден или удален", id);
                throw new RuntimeException("not found");
            }
            UserEntity updatedUser = user.get();
            String photoUrl = minioService.uploadFile(multipartFile);
            updatedUser.setPhotoUrl(photoUrl);
            userRepository.save(updatedUser);
            log.info("Фото пользователя с ID: {} успешно обновлено", id);
        } catch (Exception e) {
            log.error("Ошибка при обновлении фото пользователя с ID: {}", id, e);
            throw e;
        }
    }

    @Transactional
    public void softRemove(Long id) {
        log.info("Мягкое удаление пользователя с ID: {}", id);
        try {
            Optional<UserEntity> user = userRepository.findById(id);
            if (user.isEmpty()) {
                log.warn("Пользователь с ID: {} не найден", id);
                throw new RuntimeException("not found");
            }
            UserEntity updatedUser = user.get();
            updatedUser.setDeleted_at(LocalDateTime.now());
            userRepository.save(updatedUser);
            log.info("Пользователь с ID: {} успешно помечен как удаленный", id);
        } catch (Exception e) {
            log.error("Ошибка при мягком удалении пользователя с ID: {}", id, e);
            throw e;
        }
    }

    private Double calculateAverageRating(List<ReviewEntity> allReviews) {
        if (allReviews.isEmpty()) {
            return 0.0;
        }
        return Math.round(
                allReviews.stream().mapToInt(ReviewEntity::getRating).sum() * 1.0 / allReviews.size() * 100) / 100.0;
    }
}
