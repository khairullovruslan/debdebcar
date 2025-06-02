package ru.itis.khairullovruslan.config.converter;

import org.jetbrains.annotations.NotNull;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import ru.itis.khairullovruslan.entity.TripStatus;

@Component
public class TripStatusConverter implements Converter<String, TripStatus> {
    @NotNull
    @Override
    public TripStatus convert(String source) {
        return TripStatus.valueOf(source.toUpperCase());
    }
}
