package com.lokesh.spring_boot.dto;

import lombok.*;

@Builder
@Data
@ToString
@AllArgsConstructor @NoArgsConstructor
public class UserResponseDto {
    Long userId;
    String responseMessage;
}
