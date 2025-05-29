package ru.itis.khairullovruslan.dto.user;

import lombok.*;
import ru.itis.khairullovruslan.dto.ReviewDTO;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private Long id;

    private String login;
    private String email;
    private String phoneNumber;

    private String photoUrl;
    private UserMetadataRequest metadata;
    @Builder.Default
    private List<ReviewDTO> reviews = new ArrayList<>();

}
