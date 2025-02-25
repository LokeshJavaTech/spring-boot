package com.lokesh.spring_boot.repository;

import com.lokesh.spring_boot.model.User;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    UserRepository userRepository;

    User user;

    @BeforeEach
    void beforeEach() {
        user = User.builder().name("Lokesh").mobileNumber("123").city("Noida").build();
        userRepository.save(user);
    }

    @AfterEach
    void afterEach() {
        user = null;
        userRepository.deleteAll();
    }

    @Test
    @DisplayName("Test find by city method, with user found in database.")
    void testFindByCity_Found() {
        List<User> userList = userRepository.findByCity("Noida");
        Assertions.assertThat(userList.size()).isEqualTo(1);
        Assertions.assertThat(userList.get(0).getName()).isEqualTo("Lokesh");
        Assertions.assertThat(userList.get(0).getMobileNumber()).isEqualTo("123");
        Assertions.assertThat(userList.get(0).getCity()).isEqualTo("Noida");
    }

    @Test
    @DisplayName("Test find by city method, with user not found in database.")
    void testFindByCity_NotFound() {
        List<User> userList = userRepository.findByCity("Gurgaon");
        Assertions.assertThat(userList.size()).isEqualTo(0);
    }

}
