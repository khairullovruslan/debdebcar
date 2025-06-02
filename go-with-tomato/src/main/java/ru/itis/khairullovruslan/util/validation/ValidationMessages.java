package ru.itis.khairullovruslan.util.validation;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ValidationMessages {
    public final static class Page {
        public final static String LIMIT_POSITIVE = "limit должен быть больше 0";
        public final static String OFFSET_NON_NEGATIVE = "offset должен быть неотрицательным";
    }

    public final static class Review {
        public final static String RATING_MIN_VALUE = "Рейтинг должен быть не меньше 1";
        public final static String RATING_MAX_VALUE = "Рейтинг должен быть не больше 5";
        public final static String DESCRIPTION_MAX_LENGTH = "Описание отзыва не может превышать 350 символов";


    }

    public final static class Route {
        public final static String INFORMATION_NOT_BLANK = "Информация о маршруте не может быть пустой";
        public final static String INFORMATION_TYPE_NOT_BLANK = "Тип информации должен быть указан";
        public final static String START_POINT_NOT_BLANK = "Начальная точка маршрута должна быть указана";
        public final static String FINISH_POINT_NOT_BLANK = "Начальная точка маршрута должна быть указана";
        public final static String DISTANCE_MUST_BE_POSITIVE = "Дистанция должна быть положительным числом";

    }

    public final static class Point {
        public final static String COORDINATE_NOT_BLANK = "Координаты точки должны быть указаны";
        public final static String NAME_NOT_BLANK = "Название точки должно быть указано";
        public final static String COUNTRY_NOT_BLANK = "Страна должна быть указана";
        public final static String LAT_NOT_BLANK = "Широта должна быть указана";
        public final static String LNG_NOT_BLANK = "Долгота должна быть указана";





    }

    public final static class Trip {
        public final static String DATE_MUST_BE_IN_FUTURE = "Дата и время поездки должны быть в будущем";
        public final static String DATE_NOT_BLANK = "Дата и время поездки должны быть указаны";
        public final static String AVAILABLE_SEATS_NOT_BLANK = "Количество доступных мест должно быть указано";
        public final static String AVAILABLE_SEATS_MUST_BE_POSITIVE = "Количество доступных мест должно быть не менее 1";
        public final static String PRICE_MUST_BE_POSITIVE = "Цена должна быть положительным числом";
        public final static String PRICE_MUST_BE_NOT_BLANK = "Цена должна быть указана";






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
