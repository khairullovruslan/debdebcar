package ru.itis.khairullovruslan.controllers.rest;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.service.UserService;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserRestController {
    private final UserService userService;

    @PutMapping("/edit/{userId}")
    public ResponseEntity<UserEditDTO> edit(
            @RequestBody UserEditDTO userEdit,
            @PathVariable("userId") Long id) {
        userService.update(id, userEdit);

        return ResponseEntity.ok(userEdit);

    }

    @PostMapping("/delete/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable("userId") Long id) {
        userService.softRemove(id);
    }

    @PostMapping("/edit/upload/{userId}")
    public ResponseEntity<UserEditDTO> editPhoto(
            @PathVariable("userId") Long id,
            @RequestParam("image") MultipartFile multipartFile) {
        userService.updatePhoto(id, multipartFile);
        return ResponseEntity.ok(null);

    }
}
