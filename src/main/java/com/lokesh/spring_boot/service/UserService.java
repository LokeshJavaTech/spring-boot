package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.repository.UserRepository;
import com.lokesh.spring_boot.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public User addUser(User user) {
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