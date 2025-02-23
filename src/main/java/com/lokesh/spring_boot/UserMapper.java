package com.lokesh.spring_boot;

import com.lokesh.spring_boot.dto.UserDto;
import com.lokesh.spring_boot.model.User;

public class UserMapper {

    public static User userDtoToUser(UserDto userDto) {
        return User.builder()
                .name(userDto.getName())
                .mobileNumber(userDto.getMobileNumber())
                .city(userDto.getCity())
                .build();
    }

}
