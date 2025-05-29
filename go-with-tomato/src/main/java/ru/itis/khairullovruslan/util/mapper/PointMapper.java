package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.Named;
import ru.itis.khairullovruslan.dto.PointDTO;
import ru.itis.khairullovruslan.dto.route.RouteDTO;
import ru.itis.khairullovruslan.entity.PointEntity;
import ru.itis.khairullovruslan.entity.RouteEntity;
import ru.itis.khairullovruslan.entity.RouteIntermediatePointsEntity;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PointMapper {

    @Mapping(source = "coordPoint.lat", target = "lat")
    @Mapping(source = "coordPoint.lng", target = "lng")
    @Mapping(target = "id", ignore = true)
    PointEntity toEntity(PointDTO pointDTO);


    @Named("toResponse")
    @Mapping(source = "lat", target = "coordPoint.lat")
    @Mapping(source = "lng", target = "coordPoint.lng")
    PointDTO toResponse(PointEntity pointDTO);

    @Named("toResponseIntermediatePoints")
    default List<PointDTO> toResponseIntermediatePoints(List<RouteIntermediatePointsEntity> intermediatePointsEntities){
        return intermediatePointsEntities.stream().map(
                p -> toResponse(p.getPoint())).toList();
    }
}

