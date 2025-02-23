package com.lokesh.spring_boot.dto;

import com.lokesh.spring_boot.model.User;
import lombok.*;

import java.util.List;

@Builder
@Data
@ToString
@AllArgsConstructor @NoArgsConstructor
public class UserResponseDto {
    Long userId;
    User user;
    List<User> userList;
    String responseMessage;
}
