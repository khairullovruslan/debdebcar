package ru.itis.khairullovruslan.util.validation;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ValidationMessages {
    public final static class Page {
        public final static String LIMIT_POSITIVE = "limit должен быть больше 0";
        public final static String OFFSET_NON_NEGATIVE = "offset должен быть неотрицательным";
    }

    public final static class Photo {
        public final static String FILE_SIZE_EXCEEDED = "Размер каждого файла не должен превышать 5 МБ";
    }


    public final static class User {
        public final static String LOGIN_NOT_BLANK = "Логин не должен быть пустым";
        public final static String PASSWORD_NOT_BLANK = "Пароль не должен быть пустым";
        public final static String EMAIL_NOT_BLANK = "Почта не должна быть пустой";
        public final static String EMAIL_VALID = "Почта должна быть валидной";
        public final static String EMAIL_UNIQUE = "Пользователь с таким email уже зарегистрирован";


        public final static String LOGIN_UNIQUE = "Пользователь с таким логином уже зарегистрирован";
        public final static String LOGIN_MAX_SIZE = "Логин не должен превышать 50 символов";
        public final static String LOGIN_MIN_SIZE = "Логин не должен быть меньше 3 символов";
        public final static String PASSWORD_MIN_SIZE = "Пароль не должен быть меньше 6 символов";
        public final static String PASSWORD_MAX_SIZE = "Логин не должен превышать 100 символов";
        public final static String EMAIL_MAX_SIZE = "Почта не должна превышать 100 символов";

        public final static String PHONE_VALID = "Номер телефона должен начинаться с «+7» или «8» и содержать 10 цифр";
    }

}
