package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.UserMapper;
import com.lokesh.spring_boot.dao.UserDao;
import com.lokesh.spring_boot.dto.UserDto;
import com.lokesh.spring_boot.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserDao userDao;

    public User addUser(UserDto userDto) {
        User user = UserMapper.userDtoToUser(userDto);
        return userDao.addUser(user);
    }

    public User findUserById(Long id) {
        return userDao.findUserById(id);
    }

    public List<User> findAll() {
        return userDao.findAll();
    }

    public boolean deleteUserById(Long id) {
        return userDao.deleteUserById(id);
    }
}