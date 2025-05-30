package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class UniqueArgumentException extends ServiceException{

    public UniqueArgumentException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
