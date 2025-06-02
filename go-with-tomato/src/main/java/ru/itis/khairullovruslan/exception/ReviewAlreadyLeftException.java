package ru.itis.khairullovruslan.exception;

import org.springframework.http.HttpStatus;

public class ReviewAlreadyLeftException extends ServiceException{
    public ReviewAlreadyLeftException() {
        super("review already left", HttpStatus.BAD_REQUEST);
    }
}
