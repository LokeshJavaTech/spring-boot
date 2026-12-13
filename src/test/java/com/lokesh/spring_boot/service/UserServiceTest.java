package com.lokesh.spring_boot.service;

import com.lokesh.spring_boot.model.User;
import com.lokesh.spring_boot.repository.UserRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Optional;

//@SpringBootTest
//@ActiveProfiles(profiles = "test")
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    //@Autowired
    @InjectMocks
    UserService userService;

    @Mock
    UserRepository userRepository;

    @Captor
    ArgumentCaptor<User> userArgumentCaptor;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(userService, "defaultCity", "Test_Gurgaon");
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    @DisplayName("Test add user with user city blank")
    void testAddUser_UserCityBlank() {
        User user = User.builder().name("Lokesh").mobileNumber("123").build();

        userService.addUser(user);

        Mockito.verify(userRepository).save(userArgumentCaptor.capture());
        User savedUser = userArgumentCaptor.getValue();
        Assertions.assertThat(savedUser.getName()).isEqualTo("Lokesh");
        Assertions.assertThat(savedUser.getMobileNumber()).isEqualTo("123");
        Assertions.assertThat(savedUser.getCity()).isEqualTo("Test_Gurgaon");
    }

    @Test
    @DisplayName("Test add user with user city not blank")
    void testAddUser_UserCityNotBlank() {
        User user = User.builder().name("Lokesh").mobileNumber("123").city("Noida").build();

        userService.addUser(user);

        Mockito.verify(userRepository).save(userArgumentCaptor.capture());
        User savedUser = userArgumentCaptor.getValue();
        Assertions.assertThat(savedUser.getName()).isEqualTo("Lokesh");
        Assertions.assertThat(savedUser.getMobileNumber()).isEqualTo("123");
        Assertions.assertThat(savedUser.getCity()).isEqualTo("Noida");
    }

    @Test
    @DisplayName("Test find user by id")
    void testFindUserById() {
        User user = User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(user));

        User actualUser = userService.findUserById(100L);

        Assertions.assertThat(actualUser.getId()).isEqualTo(100L);
        Assertions.assertThat(actualUser.getName()).isEqualTo("Lokesh");
        Assertions.assertThat(actualUser.getMobileNumber()).isEqualTo("123");
        Assertions.assertThat(actualUser.getCity()).isEqualTo("Noida");
    }

    @Test
    @DisplayName("Test find all users")
    void testFindAll() {
        List<User> userList = List.of(
                User.builder().name("Lokesh").mobileNumber("123").city("Noida").build(),
                User.builder().name("Sumit").mobileNumber("456").city("Gurgaon").build()
        );
        Page<User> userPage = new PageImpl<>(userList, PageRequest.of(0, 5), userList.size());
        Mockito.when(userRepository.findAll(Mockito.any(PageRequest.class))).thenReturn(userPage);

        Page<User> actualUserPage = userService.findAll(0, 5, "name", "asc");

        List<User> actualUserList = actualUserPage.getContent();
        Assertions.assertThat(actualUserList.size()).isEqualTo(2);
        Assertions.assertThat(actualUserList.get(0).getName()).isEqualTo("Lokesh");
        Assertions.assertThat(actualUserList.get(0).getMobileNumber()).isEqualTo("123");
        Assertions.assertThat(actualUserList.get(0).getCity()).isEqualTo("Noida");    }

    @Test
    @DisplayName("Test update user with incorrect user id")
    void testUpdateUser_IncorrectUserId() {
        User user = User.builder().name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userRepository.findById(Mockito.anyLong())).thenReturn(Optional.empty());

        User updatedUser = userService.updateUser(100L, user);

        Assertions.assertThat(updatedUser).isNull();
    }

    @Test
    @DisplayName("Test update user with Correct user id")
    void testUpdateUser_CorrectUserId() {
        User dbExistingUser = User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(dbExistingUser));
        User updatingUser = User.builder().name("Sumit").mobileNumber("456").city("New Delhi").build();

        User updatedUser = userService.updateUser(10L, updatingUser);

        Assertions.assertThat(updatedUser.getId()).isEqualTo(100L);
        Assertions.assertThat(updatedUser.getName()).isEqualTo("Sumit");
        Assertions.assertThat(updatedUser.getMobileNumber()).isEqualTo("456");
        Assertions.assertThat(updatedUser.getCity()).isEqualTo("New Delhi");
    }

    @Test
    @DisplayName("Test Delete user by id with Incorrect user id")
    void testDeleteUserById_IncorrectUserId() {
        Mockito.when(userRepository.findById(Mockito.anyLong())).thenReturn(Optional.empty());

        boolean isUserDeleted = userService.deleteUserById(10L);

        Assertions.assertThat(isUserDeleted).isFalse();
    }

    @Test
    @DisplayName("Test Delete user by id with Correct user id")
    void testDeleteUserById_CorrectUserId() {
        User dbExistingUser = User.builder().id(100L).name("Lokesh").mobileNumber("123").city("Noida").build();
        Mockito.when(userRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(dbExistingUser));

        boolean isUserDeleted = userService.deleteUserById(10L);

        Assertions.assertThat(isUserDeleted).isTrue();
    }

}