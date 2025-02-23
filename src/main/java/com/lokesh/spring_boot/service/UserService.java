package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.UserMapper;
import com.lokesh.spring_boot.repository.UserRepository;
import com.lokesh.spring_boot.dto.UserDto;
import com.lokesh.spring_boot.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User addUser(UserDto userDto) {
        User user = UserMapper.userDtoToUser(userDto);
        return userRepository.save(user);
    }

    public User findUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public boolean deleteUserById(Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null)
            return false;
        userRepository.delete(user);
        return true;
    }
}