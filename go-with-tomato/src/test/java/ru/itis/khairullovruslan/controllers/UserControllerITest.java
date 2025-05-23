package ru.itis.khairullovruslan.controllers;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.khairullovruslan.dto.user.UserDTO;
import ru.itis.khairullovruslan.entity.UserEntity;
import ru.itis.khairullovruslan.repository.UserRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@ActiveProfiles("test")
@Sql(scripts = "/test_users.sql", executionPhase = Sql.ExecutionPhase.BEFORE_TEST_METHOD)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserControllerITest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    private static final Long TEST_USER_ID = 101L;

    @Test
    @Order(1)
    void testGetUserById_ShouldShowProfilePage() throws Exception {
        mockMvc.perform(get("/users/{userId}", TEST_USER_ID))
                .andExpect(status().isOk())
                .andExpect(view().name("profile"))
                .andExpect(model().attributeExists("user"));

        MvcResult result = mockMvc.perform(get("/users/{userId}", TEST_USER_ID))
                .andReturn();

        UserDTO user = (UserDTO) result.getModelAndView().getModel().get("user");
        assertThat(user.getLogin()).isEqualTo("testuser");
    }

    @Test
    @Order(2)
    void testEditForm_ShouldShowEditPage() throws Exception {
        mockMvc.perform(get("/users/edit/{userId}", TEST_USER_ID))
                .andExpect(status().isOk())
                .andExpect(view().name("edit"))
                .andExpect(model().attributeExists("user"));
    }

    @Test
    @Order(3)
    void testDeleteUser_ShouldRemoveFromDatabase() throws Exception {
        mockMvc.perform(get("/users/edit/delete/{userId}", TEST_USER_ID))
                .andExpect(status().isFound())
                .andExpect(redirectedUrl("/"));

        Optional<UserEntity> deletedUser = userRepository.findById(TEST_USER_ID);
        assertThat(deletedUser).isEmpty();
    }
}