package org.jsr.mvc.taskmanagementapi.controller;

import org.jsr.mvc.taskmanagementapi.dto.TaskCreateDto;
import org.jsr.mvc.taskmanagementapi.dto.TaskResponseDto;
import org.jsr.mvc.taskmanagementapi.entity.Task;
import org.jsr.mvc.taskmanagementapi.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<TaskResponseDto> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public TaskResponseDto getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public TaskResponseDto updateTask(@PathVariable Long id, @RequestBody TaskCreateDto dto) {
        return taskService.updateTask(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @PostMapping
    public TaskResponseDto createTask(@RequestBody TaskCreateDto dto) {
        return taskService.createTask(dto);
    }
}
