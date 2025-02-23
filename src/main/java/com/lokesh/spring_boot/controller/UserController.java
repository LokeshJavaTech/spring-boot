package com.lokesh.spring_boot.controller;

import com.lokesh.spring_boot.dto.UserDto;
import com.lokesh.spring_boot.dto.UserResponseDto;
import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@RequestBody UserDto userDto) {
        User user = userService.addUser(userDto);
        if (user != null)
            return ResponseEntity.ok(UserResponseDto.builder()
                        .userId(user.getId())
                        .responseMessage("User Saved Successfully.")
                        .build());
        else
            return ResponseEntity.ok(UserResponseDto.builder()
                    .userId(user.getId())
                    .responseMessage("User already exist with the same user id.")
                    .build());
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(@PathVariable("id") Long id) {
        User user = userService.findUserById(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> userList = userService.findAll();
        return ResponseEntity.ok(userList);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<UserResponseDto> deleteUser(@PathVariable("userId") Long id) {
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
