package com.lokesh.spring_boot.dao;

import com.lokesh.spring_boot.model.User;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDao implements InitializingBean {

    private List<User> inmemoryUserList;

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Initialized in-memory user list!!");
        this.inmemoryUserList = new ArrayList<>();
    }

    public User addUser(User user) {
        System.out.println("Adding user in Repository");
        boolean sameIdUserExists = inmemoryUserList.stream()
                .anyMatch(u -> u.getId().equals(user.getId()));
        if (sameIdUserExists)
            return null;
        else {
            this.inmemoryUserList.add(user);
            return user;
        }
    }

    public User findUserById(Long id) {
        System.out.println("finding user from Repository: "+id);
        return inmemoryUserList.stream()
                .filter(u -> u.getId() == id)
                .findAny()
                .orElse(null);
    }

    public List<User> findAll() {
        System.out.println("finding all users from Repository: ");
        return inmemoryUserList;
    }

    public boolean deleteUserById(Long id) {
        System.out.println("deleting user from Repository: "+id);
        User user = findUserById(id);
        if (user != null) {
            inmemoryUserList.remove(user);
            return Boolean.TRUE;
        } else
            return Boolean.FALSE;
    }
}
