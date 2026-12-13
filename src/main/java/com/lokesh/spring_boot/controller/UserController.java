package com.lokesh.spring_boot.controller;

import com.lokesh.spring_boot.dto.UserResponseDto;
import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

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
    public ResponseEntity<UserResponseDto> getAllUsers(
            @RequestParam(name = "pageNo", defaultValue = "0") int pageNo,
            @RequestParam(name = "pageSize", defaultValue = "5") int pageSize,
            @RequestParam(name = "sortField", defaultValue = "name") String sortField,
            @RequestParam(name = "sortType", defaultValue = "asc") String sortType
    ) {
        Page<User> userPage = userService.findAll(pageNo, pageSize, sortField, sortType);
        return ResponseEntity.ok(UserResponseDto.builder()
                .userPage(userPage)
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
