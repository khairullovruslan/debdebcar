package ru.itis.khairullovruslan.controllers.handler;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Hidden
@ControllerAdvice(basePackages = {"ru.itis.khairullovruslan.controllers.mvc"})
public class GlobalExceptionHandler {

    // 404 - Resource Not Found
    @ExceptionHandler(NoResourceFoundException.class)
    public ModelAndView handleNotFound() {
        return buildErrorModel("404 — Not Found", "Страница не найдена", "error404");
    }

    // 400 - Bad Request
    @ExceptionHandler(IllegalArgumentException.class)
    public ModelAndView handleBadRequest() {
        return buildErrorModel("400 — Bad Request", "Некорректный запрос", "error400");
    }

    // 500 - Internal Server Error
    @ExceptionHandler(Exception.class)
    public ModelAndView handleServerError() {
        return buildErrorModel("500 — Internal Server Error", "Произошла внутренняя ошибка сервера", "error500");
    }

    // Универсальный метод построения модели
    private ModelAndView buildErrorModel(String title, String header, String message) {
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("title", title);
        modelAndView.addObject("header", header);
        modelAndView.addObject("message", message);
        return modelAndView;
    }
}