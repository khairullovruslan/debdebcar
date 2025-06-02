package ru.itis.khairullovruslan.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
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
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final MinioService minioService;
    private final ReviewMapper reviewMapper;

    public Optional<UserDTO> getById(Long id) {
        Optional<UserEntity> user = userRepository.findById(id);
        if (user.isEmpty() || user.get().getDeleted_at() != null) {
            throw new RuntimeException("not found");
        }
        return user.map(u -> userMapper.toResponse(u, minioService));
    }

    @Transactional
    public Optional<ProfileDto> getBaseInfoAndMetadataById(Long id) {
        Optional<UserEntity> userOpt = userRepository.findUserWithTripsAndReviews(id);

        if (userOpt.isEmpty() || userOpt.get().getDeleted_at() != null) {
            throw new UserNotFoundException("not found");
        }

        UserEntity user = userOpt.get();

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

        return Optional.of(profileDto);
    }



    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public void update(Long id, UserEditDTO userEdit) {
        Optional<UserEntity> user = userRepository.findById(id);
        if (user.isEmpty() || user.get().getDeleted_at() != null) {
            throw new RuntimeException("not found");
        }
        if (!user.get().getLogin().equals(userEdit.login()) &&
                userRepository.existsByLogin(userEdit.login())) {
            throw new UniqueArgumentException(LOGIN_UNIQUE);
        }
        if (!user.get().getEmail().equals(userEdit.email()) &&
                userRepository.existsByEmail(userEdit.email())) {
            throw new UniqueArgumentException(EMAIL_UNIQUE);
        }
        UserEntity updatedUser = user.get();
        updatedUser.setEmail(userEdit.email());
        updatedUser.setLogin(userEdit.login());
        updatedUser.setPhoneNumber(userEdit.phoneNumber());
        userRepository.save(updatedUser);
    }

    @Transactional
    public void updatePhoto(Long id, MultipartFile multipartFile) {
        Optional<UserEntity> user = userRepository.findById(id);
        if (user.isEmpty() || user.get().getDeleted_at() != null) {
            throw new RuntimeException("not found");
        }
        UserEntity updatedUser = user.get();
        updatedUser.setPhotoUrl(minioService.uploadFile(multipartFile));
        userRepository.save(updatedUser);

    }

    @Transactional
    public void softRemove(Long id) {
        Optional<UserEntity> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new RuntimeException("not found");
        }
        UserEntity updatedUser = user.get();
        updatedUser.setDeleted_at(LocalDateTime.now());
        userRepository.save(updatedUser);
    }

    private Double calculateAverageRating(List<ReviewEntity> allReviews) {
        return Math.round(
                allReviews.stream().mapToInt(ReviewEntity::getRating).sum() * 1.0 / allReviews.size() * 100) / 100.0;
    }

}
