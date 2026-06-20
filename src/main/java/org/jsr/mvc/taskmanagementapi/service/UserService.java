package org.jsr.mvc.taskmanagementapi.service;

import org.jsr.mvc.taskmanagementapi.dto.UserRegistrationDto;
import org.jsr.mvc.taskmanagementapi.dto.UserResponseDto;
import org.jsr.mvc.taskmanagementapi.entity.User;
import org.jsr.mvc.taskmanagementapi.repo.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDto createUser(UserRegistrationDto dto) {
        User user = User.builder()
                .username(dto.username())
                .email(dto.email())
                .password(passwordEncoder.encode(dto.password()))
                .build();

        User savedUser = userRepository.save(user);

        return new UserResponseDto(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail()
        );
    }

    public List<UserResponseDto> getAllUsers() {
        List<User> users = userRepository.findAll();

        List<UserResponseDto> responseList = new ArrayList<>();

        for (User user : users) {
            UserResponseDto dto = new UserResponseDto(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail()
            );
            responseList.add(dto);
        }

        return responseList;
    }
}
