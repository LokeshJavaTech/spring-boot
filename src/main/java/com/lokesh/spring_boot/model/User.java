package com.lokesh.spring_boot.model;

import lombok.*;

@Builder
@Data
@ToString
@AllArgsConstructor @NoArgsConstructor
public class User {
    private Long id;
    private String name;
    private String mobileNumber;
    private String city;
}
