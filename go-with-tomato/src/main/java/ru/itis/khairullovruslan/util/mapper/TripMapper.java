package ru.itis.khairullovruslan.util.mapper;

import org.mapstruct.*;
import ru.itis.khairullovruslan.dto.trip.TripDTO;
import ru.itis.khairullovruslan.entity.TripEntity;
import ru.itis.khairullovruslan.entity.TripStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = {RouteMapper.class, UserMapper.class})
public interface TripMapper {

    @Mapping(source = "status", target = "status", qualifiedByName = "mapToDto")
    @Mapping(target = "route", source = "route", qualifiedByName = "toResponse")
    @Mapping(target = "owner", source = "user", qualifiedByName = "toResponseWithMinimalInfo")
    @Mapping(target = "tripDateTimeFormatted", source = "tripDateTime", qualifiedByName = "convertTime")
    @Mapping(target = "participants", source = "participants", qualifiedByName = "toResponseWithMinimalInfo")
    TripDTO toResponse(TripEntity tripEntity);

    @Mapping(target = "status", ignore = true)
    TripEntity toEntity(TripDTO tripDTO);

    @Named("mapToDto")
    default TripStatus mapToDto(String tripStatus){
        return TripStatus.valueOf(tripStatus);
    }

    @Named("convertTime")
    default String convertTime(LocalDateTime dateTime){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy, HH:mm", new Locale("ru"));
        return dateTime.format(formatter);
    }

}

