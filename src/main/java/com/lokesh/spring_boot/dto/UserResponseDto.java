package com.lokesh.spring_boot.dto;

import com.lokesh.spring_boot.model.User;
import lombok.*;
import org.springframework.data.domain.Page;

@Builder
@Data
@ToString
@AllArgsConstructor @NoArgsConstructor
public class UserResponseDto {
    Long userId;
    User user;
    Page<User> userPage;
    String responseMessage;
}
