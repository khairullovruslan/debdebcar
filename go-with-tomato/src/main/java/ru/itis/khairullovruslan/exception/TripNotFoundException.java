package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class TripNotFoundException extends ServiceException{
    public TripNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
