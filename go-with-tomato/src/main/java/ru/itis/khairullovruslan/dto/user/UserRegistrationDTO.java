package ru.itis.khairullovruslan.dto.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;


@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public record UserRegistrationDTO

        (
//                @ValidLogin
                @JsonProperty("loginUser")
                String login,
//                @ValidPassword
                @JsonProperty("password")
                String password,
//                @Email(message = "Email имеет некорректный формат")
//                @ValidEmail
                @JsonProperty("email")
                String email,
//                @ValidPhoneNumber
                @JsonProperty("phoneNumber")
                String phoneNumber) {
}
