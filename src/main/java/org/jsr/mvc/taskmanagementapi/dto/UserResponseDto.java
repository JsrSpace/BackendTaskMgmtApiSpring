package org.jsr.mvc.taskmanagementapi.dto;


public record UserResponseDto(
        Long id,
        String username,
        String email
) { }
