package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import ru.itis.khairullovruslan.dto.TripDTO;
import ru.itis.khairullovruslan.dto.TripStatus;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.TripEntity;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = {PointMapper.class})
public interface RouteMapper {

    @Named("toResponse")
    @Mapping(target = "start", source = "startPoint", qualifiedByName = "toResponse")
    @Mapping(target = "finish", source = "finishPoint",  qualifiedByName = "toResponse")
    @Mapping(target = "others", source = "intermediatePoints",  qualifiedByName = "toResponseIntermediatePoints")
    RouteDTO toResponse(RouteEntity route);

//    RouteEntity toEntity(RouteDTO routeDTO);

}

