package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.entity.UserEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserDTO toResponse(UserEntity user);
}

