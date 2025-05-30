package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class UserNotFoundException extends ServiceException{
    public UserNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
