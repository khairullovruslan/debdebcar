package ru.itis.khairullovruslan.controllers.handler;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Hidden
@ControllerAdvice(basePackages = {"ru.itis.khairullovruslan.controllers.mvc"})
public class GlobalExceptionHandler {



    @ExceptionHandler(NoResourceFoundException.class)
    public final String onNotFound(NoResourceFoundException exception) {
        System.out.println("не найдено");
        return "error404";
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public final String illegal(IllegalArgumentException exception) {
        return "error400";
    }
    @ExceptionHandler(Exception.class)
    public final String onAllExceptions(Exception exception) {
        exception.printStackTrace();
        return "error500";
    }
}