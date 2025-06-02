package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class NoAccessException extends ServiceException{
    public NoAccessException(String message) {
        super(message, HttpStatus.FORBIDDEN);
    }
}
