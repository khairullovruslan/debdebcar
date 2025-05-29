package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.*;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.dto.TripStatus;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.entity.TripEntity;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.service.MinioService;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = {RouteMapper.class, UserMapper.class})
public interface TripMapper {

    @Mapping(source = "status", target = "status", qualifiedByName = "mapToDto")
    @Mapping(target = "route", source = "route", qualifiedByName = "toResponse")
    @Mapping(target = "owner", source = "user", qualifiedByName = "toResponseWithMinimalInfo")
    @Mapping(target = "participants", source = "participants", qualifiedByName = "toResponseWithMinimalInfo")
    TripDTO toResponse(TripEntity tripEntity);

    @Mapping(target = "status", ignore = true)
    TripEntity toEntity(TripDTO tripDTO);

    @Named("mapToDto")
    default TripStatus mapToDto(ru.itis.khairullovruslan.entity.TripStatus tripStatus){
        return TripStatus.getByName(tripStatus.name());
    }

}

