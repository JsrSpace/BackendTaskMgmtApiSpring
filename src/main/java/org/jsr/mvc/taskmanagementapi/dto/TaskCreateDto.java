package org.jsr.mvc.taskmanagementapi.dto;

import org.jsr.mvc.taskmanagementapi.entity.TaskStatus;

public record TaskCreateDto(
        String title,
        String description,
        TaskStatus status,
        Long userId
) { }
