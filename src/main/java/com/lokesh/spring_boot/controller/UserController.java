package com.lokesh.spring_boot.controller;

import com.lokesh.spring_boot.dto.UserResponseDto;
import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@RequestBody User user) {
        user = userService.addUser(user);
        return ResponseEntity.ok(UserResponseDto.builder()
                .user(user)
                .responseMessage("User Saved Successfully.")
                .build());
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable("id") Long id) {
        User user = userService.findUserById(id);
        if (user != null)
            return ResponseEntity.ok(UserResponseDto.builder()
                    .user(user)
                    .responseMessage("User Found Successfully.")
                    .build());
        else
            return ResponseEntity.ok(UserResponseDto.builder()
                    .userId(id)
                    .responseMessage("User not found with given id.")
                    .build());
    }

    @GetMapping
    public ResponseEntity<UserResponseDto> getAllUsers() {
        List<User> userList = userService.findAll();
        if (CollectionUtils.isEmpty(userList))
            return ResponseEntity.ok(UserResponseDto.builder()
                    .responseMessage("No users found.")
                    .build());
        else
            return ResponseEntity.ok(UserResponseDto.builder()
                    .userList(userList)
                    .responseMessage("Users Found Successfully.")
                    .build());
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable("id") Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        if (updatedUser != null)
            return ResponseEntity.ok(UserResponseDto.builder()
                    .user(updatedUser)
                    .responseMessage("User Updated Successfully.")
                    .build());
        else
            return ResponseEntity.ok(UserResponseDto.builder()
                    .userId(id)
                    .responseMessage("User not found with given id.")
                    .build());
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<UserResponseDto> deleteUser(@PathVariable("id") Long id) {
        boolean isUserDeleted = userService.deleteUserById(id);
        if (isUserDeleted)
            return ResponseEntity.ok(UserResponseDto.builder()
                    .userId(id)
                    .responseMessage("User Deleted Successfully.")
                    .build());
        else
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(UserResponseDto.builder()
                        .userId(id)
                        .responseMessage("User not found with provided user id.")
                        .build());
    }
}
