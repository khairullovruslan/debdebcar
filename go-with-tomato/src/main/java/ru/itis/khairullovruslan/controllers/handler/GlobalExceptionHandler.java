package ru.itis.khairullovruslan.controllers.handler;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice(basePackages = {"ru.itis.khairullovruslan.controllers.mvc"})
public class GlobalExceptionHandler {



    @ExceptionHandler(NoResourceFoundException.class)
    public final String onNotFound(NoResourceFoundException exception) {
        System.out.println("не найдено");
        return "error/403";
    }

    @ExceptionHandler(Exception.class)
    public final String onAllExceptions(Exception exception) {
        exception.printStackTrace();
        return "error/500";
    }
}