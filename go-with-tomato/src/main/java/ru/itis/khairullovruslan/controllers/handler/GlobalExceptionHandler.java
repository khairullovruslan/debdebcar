package ru.itis.khairullovruslan.controllers.handler;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Hidden
@ControllerAdvice(basePackages = {"ru.itis.khairullovruslan.controllers.mvc"})
public class GlobalExceptionHandler {

    @ExceptionHandler(NoResourceFoundException.class)
    public ModelAndView handleNotFound() {
        return buildErrorModel("404 — Not Found", "Страница не найдена", "error404");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ModelAndView handleBadRequest() {
        return buildErrorModel("400 — Bad Request", "Некорректный запрос", "error400");
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView handleServerError() {
        return buildErrorModel("500 — Internal Server Error", "Произошла внутренняя ошибка сервера", "error500");
    }

    private ModelAndView buildErrorModel(String title, String header, String message) {
        ModelAndView modelAndView = new ModelAndView("error");
        modelAndView.addObject("title", title);
        modelAndView.addObject("header", header);
        modelAndView.addObject("message", message);
        return modelAndView;
    }
}