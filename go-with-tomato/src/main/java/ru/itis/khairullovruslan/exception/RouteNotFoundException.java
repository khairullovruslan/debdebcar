package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class RouteNotFoundException extends ServiceException{
    public RouteNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
