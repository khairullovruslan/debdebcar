package ru.itis.khairullovruslan.controllers;


import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/user")
public class ProfileController {

    @GetMapping
    public String getUserProfile(Model model) {
        return "profile";
    }
    @GetMapping("/{userId}")
    public String getUserProfile(UUID uuid, Model model) {
        return "profile";
    }

    @DeleteMapping("/profile/edit/delete")
    public String deleteUser(){
        return null;
    }
}
