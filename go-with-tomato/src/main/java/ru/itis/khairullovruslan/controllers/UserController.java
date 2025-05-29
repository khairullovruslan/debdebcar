package ru.itis.khairullovruslan.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.service.UserService;

import java.util.Optional;

@Controller
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;



    @GetMapping("/{userId}")
    public String getById(@PathVariable("userId") Long id, Model model) {
        Optional<UserDTO> user = userService.getBaseInfoAndMetadataById(id);
        if (user.isEmpty()) return "redirect:/404";
        // todo добавить сравнение
        model.addAttribute("isOwner", true);
        model.addAttribute("user", user.get());
        return "profile";
    }

    @GetMapping("/edit/delete/{userId}")
    public String delete(@PathVariable("userId") Long id) {
        userService.delete(id);
        return "redirect:/";
    }

    // todo потом userId вытаскивать из Security
    @GetMapping("/edit/{userId}")
    public String edit(@PathVariable("userId") Long id, Model model) {
        Optional<UserDTO> user = userService.getById(id);
        if (user.isEmpty()) return "redirect:/404";
        model.addAttribute("user", user.get());
        return "edit";

    }


}
