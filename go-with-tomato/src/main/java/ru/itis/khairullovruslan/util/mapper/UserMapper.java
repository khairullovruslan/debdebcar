package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.*;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.service.MinioService;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {


    @Mapping(source = "photoUrl", qualifiedByName = "generatePhotoUrl", target = "photoUrl")
    UserDTO toResponse(UserEntity user, @Context MinioService s3Service);

    UserDTO toResponseWithNotPhoto(UserEntity user);


    @Named("generatePhotoUrl")
    default String generatePhotoUrl(String id, @Context MinioService s3Service) {
        if (id == null) return null;
        return s3Service.getFileUrl(id);
    }

    @Named("toResponseWithMinimalInfo")
    UserDTO toResponseWithMinimalInfo(UserEntity user);
}

