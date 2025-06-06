package ru.itis.khairullovruslan.controllers.mvc;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ErrorController implements org.springframework.boot.web.servlet.error.ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute("jakarta.servlet.error.status_code");

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());
            String message = "Произошла внутренняя ошибка сервера.";
            String header = "500 — Internal Server Error";

            switch (statusCode) {
                case 404:
                    header = "404 — Not Found";
                    message = "К сожалению, запрашиваемая вами страница не существует или была перемещена.";
                    break;
                case 403:
                    header = "403 — Forbidden";
                    message = "У вас нет прав для просмотра этой страницы.";
                    break;
                case 400:
                    header = "400 — Bad Request";
                    message = "Некорректный запрос.";
                    break;
                case 500:
                    header = "500 — Internal Server Error";
                    message = "Произошла внутренняя ошибка сервера.";
                    break;
                default:
                    header = status + " — Ошибка";
                    message = "Неизвестная ошибка.";
            }

            model.addAttribute("title", header);
            model.addAttribute("header", header);
            model.addAttribute("message", message);
        } else {
            model.addAttribute("title", "Ошибка");
            model.addAttribute("header", "Ошибка");
            model.addAttribute("message", "Произошла неожиданная ошибка.");
        }

        return "error";
    }
}