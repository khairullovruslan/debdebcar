package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.service.UserService;

import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    private final UserService userService;
    @PutMapping("/edit/{userId}")
    public ResponseEntity<UserEditDTO> edit(
            @RequestBody UserEditDTO userEdit,
            @PathVariable("userId") Long id){
        userService.update(id, userEdit);

        return ResponseEntity.ok(userEdit);

    }
}
