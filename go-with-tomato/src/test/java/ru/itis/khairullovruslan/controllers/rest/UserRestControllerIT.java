package ru.itis.khairullovruslan.controllers.rest;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import ru.itis.khairullovruslan.dto.user.UserEditDTO;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.UserRepository;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
@Sql("/test_users.sql")
public class UserRestControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    private static final Long TEST_USER_ID = 101L;

    @Test
    void testUpdateUser_ShouldReturnOkAndUpdatedData() throws Exception {
        // given
        UserEditDTO updateDto = UserEditDTO.builder()
                .email("new_email@example.com")
                .phoneNumber("+9876543210")
                .login("new_login")
                .build();

        // when + then
        mockMvc.perform(put("/api/users/edit/{userId}", TEST_USER_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.login").value("new_login"))
                .andExpect(jsonPath("$.email").value("new_email@example.com"))
                .andExpect(jsonPath("$.phoneNumber").value("+9876543210"));

        // проверяем, что данные обновились в БД
        UserEntity updatedUser = userRepository.findById(TEST_USER_ID).orElseThrow();
        assertThat(updatedUser.getLogin()).isEqualTo("new_login");
        assertThat(updatedUser.getEmail()).isEqualTo("new_email@example.com");
        assertThat(updatedUser.getPhoneNumber()).isEqualTo("+9876543210");
    }
}