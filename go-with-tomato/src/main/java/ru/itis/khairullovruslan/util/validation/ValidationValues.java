package ru.itis.khairullovruslan.util.validation;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ValidationValues {
    public final static class Page {
        public final static String LIMIT_DEFAULT_VALUE = "10";
        public final static String OFFSET_DEFAULT_VALUE = "0";
    }

    public final static class Photo {
        public final static long FILE_MAX_BYTES_VALUE = 5 * 1024 * 1024;
    }


    public final static class User {
        public final static int LOGIN_MIX_SIZE_VALUE = 3;
        public final static int LOGIN_MAX_SIZE_VALUE = 50;
        public final static int PASSWORD_MIN_SIZE_VALUE = 6;
        public final static int PASSWORD_MAX_SIZE_VALUE = 100;
        public final static int NAME_MAX_SIZE_VALUE = 50;
        public final static int EMAIL_MAX_SIZE_VALUE = 100;
        public final static String PHONE_PATTERN = "^(\\+7)\\d{10}$";
    }

}
