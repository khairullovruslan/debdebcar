package ru.itis.khairullovruslan.util;

import lombok.experimental.UtilityClass;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.exception.UserUnauthorizedException;
import ru.itis.khairullovruslan.security.UserDetailsImpl;

@UtilityClass
public class SecurityUtils {
    public static Long getCurrentUserId(UserDetailsImpl userDetails) {
        if (userDetails == null) {
            throw new UserUnauthorizedException("Ошибка авторизации");
        }
        return userDetails.getUser().getId();
    }


}
