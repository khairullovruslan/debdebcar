package ru.itis.khairullovruslan.service;

import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.dto.user.ProfileDto;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;

import java.util.Optional;

public interface UserService {

    Optional<UserDTO> getById(Long id);

    Optional<ProfileDto> getBaseInfoAndMetadataById(Long id);

    void update(Long id, UserEditDTO userEdit);

    void updatePhoto(Long id, MultipartFile multipartFile);

    void softRemove(Long id);
}
