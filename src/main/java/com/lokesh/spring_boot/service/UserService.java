package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.repository.UserRepository;
import io.micrometer.common.util.StringUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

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

    public Page<User> findAll(int pageNo, int pageSize, String sortField, String sortType) {
        Sort.Direction sortDirection = "asc".equals(sortType) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(sortDirection, sortField);
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        return userRepository.findAll(pageable);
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