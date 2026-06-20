package org.jsr.mvc.taskmanagementapi.service;

import org.jsr.mvc.taskmanagementapi.dto.UserRegistrationDto;
import org.jsr.mvc.taskmanagementapi.dto.UserResponseDto;
import org.jsr.mvc.taskmanagementapi.entity.User;
import org.jsr.mvc.taskmanagementapi.repo.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {


    @Test
    void createUser_shouldSaveUserWithEncodedPassword() {

        UserRepository repository = mock(UserRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);


        UserService service =
                new UserService(repository, encoder);


        UserRegistrationDto dto =
                new UserRegistrationDto(
                        "jasur",
                        "jasur@gmail.com",
                        "1234"
                );


        when(encoder.encode("1234"))
                .thenReturn("hashedPassword");


        User savedUser = User.builder()
                .id(1L)
                .username("jasur")
                .email("jasur@gmail.com")
                .password("hashedPassword")
                .build();


        when(repository.save(any(User.class)))
                .thenReturn(savedUser);


        UserResponseDto result =
                service.createUser(dto);


        assertEquals("jasur", result.username());
        assertEquals("jasur@gmail.com", result.email());


        verify(encoder)
                .encode("1234");


        verify(repository)
                .save(any(User.class));
    }
}