package ru.itis.khairullovruslan.dto;

import lombok.Builder;

import java.util.List;
import java.util.Map;


@Builder
public record ExceptionMessage(
        String message,
        Map<String, List<String>> errors,
        String exceptionName) {
}
