package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class UserUnauthorizedException  extends ServiceException{
    public UserUnauthorizedException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }
}
