package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import ru.itis.khairullovruslan.dto.ReviewDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.entity.ReviewEntity;
import ru.itis.khairullovruslan.entity.RouteEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = {UserMapper.class})
public interface ReviewMapper {

    @Named("toResponse")
    @Mapping(target = "owner", source = "user", qualifiedByName = "toResponseWithMinimalInfo")
    ReviewDTO toResponse(ReviewEntity review);

    ReviewEntity toEntity(ReviewDTO routeDTO);

}

