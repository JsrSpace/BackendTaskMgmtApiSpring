package org.jsr.mvc.taskmanagementapi.controller;

import org.jsr.mvc.taskmanagementapi.dto.UserRegistrationDto;
import org.jsr.mvc.taskmanagementapi.dto.UserResponseDto;
import org.jsr.mvc.taskmanagementapi.entity.User;
import org.jsr.mvc.taskmanagementapi.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public UserResponseDto createUser(@RequestBody UserRegistrationDto user) {
        return userService.createUser(user);
    }

}
