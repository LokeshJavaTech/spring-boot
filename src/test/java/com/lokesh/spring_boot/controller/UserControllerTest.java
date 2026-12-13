package com.lokesh.spring_boot.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.service.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    MockMvc mockMvc;

    //@MockBean
    @MockitoBean
    UserService userService;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    @DisplayName("Testing Create user")
    void testCreateUser() throws Exception {
        User user = User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userService.addUser(Mockito.any())).thenReturn(user);
        String userJson = objectMapper.writeValueAsString(user);

        ResultActions resultActions = mockMvc.perform(post("/api/user")
                                                    .contentType(MediaType.APPLICATION_JSON)
                                                    .content(userJson)
        );

        resultActions.andDo(print())
                     .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Testing Get user by id")
    void testGetUserById() throws Exception{
        User user = User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userService.findUserById(Mockito.any())).thenReturn(user);

        ResultActions resultActions = mockMvc.perform(get("/api/user/{id}", 100));

        resultActions.andDo(print())
                     .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Testing Get all users")
    void testGetAllUsers() throws Exception {
        List<User> userList = List.of(User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build());
        Page<User> userPage = new PageImpl<>(
                userList,
                PageRequest.of(0, 5),
                10
        );
        Mockito.when(userService.findAll(0, 5, "name", "asc")).thenReturn(userPage);

        ResultActions resultActions = mockMvc.perform(get("/api/user"));

        resultActions.andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Testing Update user")
    void testUpdateUser() throws Exception {
        User user = User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userService.updateUser(Mockito.any(), Mockito.any())).thenReturn(user);
        String requestUserJson = objectMapper.writeValueAsString(user);

        ResultActions resultActions = mockMvc.perform(put("/api/user/{id}", 100)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestUserJson)
        );

        resultActions.andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Testing Delete user")
    void testDeleteUser() throws Exception {
        Mockito.when(userService.deleteUserById(Mockito.any())).thenReturn(true);

        ResultActions resultActions = mockMvc.perform(delete("/api/user/{id}", 1));

        resultActions.andDo(print())
                .andExpect(status().isOk());
    }
}