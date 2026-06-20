package org.jsr.mvc.taskmanagementapi.dto;

public record LoginRequestDto(
        String email,
        String password
) { }
