package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.repository.UserRepository;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Value("${user.default.city}")
    private String defaultCity;

    public User addUser(User user) {
        if (StringUtils.isBlank(user.getCity())) {
            user.setCity(defaultCity);
        }
        return userRepository.save(user);
    }

    public User findUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User updateUser(Long id, User user) {
        return userRepository.findById(id)
                .map(dbUser -> {
                    user.setId(dbUser.getId());
                    userRepository.save(user);
                    return user;
                })
                .orElse(null);
    }

    public boolean deleteUserById(Long id) {
        return userRepository.findById(id)
                .map(dbUser -> {
                    userRepository.delete(dbUser);
                    return true;
                })
                .orElse(false);
    }
}