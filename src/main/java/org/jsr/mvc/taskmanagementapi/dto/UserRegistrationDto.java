package org.jsr.mvc.taskmanagementapi.dto;

public record UserRegistrationDto(
        String username,
        String email,
        String password
) { }
