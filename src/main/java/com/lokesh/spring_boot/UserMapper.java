package com.lokesh.spring_boot;

import com.lokesh.spring_boot.dto.UserDto;
import com.lokesh.spring_boot.model.User;

public class UserMapper {

    public static User userDtoToUser(UserDto userDto) {
        return User.builder()
                .id(userDto.getId())
                .name(userDto.getName())
                .mobileNumber(userDto.getMobileNumber())
                .city(userDto.getCity())
                .build();
    }

    public static UserDto userToUserDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .mobileNumber(user.getMobileNumber())
                .city(user.getCity())
                .build();
    }
}
