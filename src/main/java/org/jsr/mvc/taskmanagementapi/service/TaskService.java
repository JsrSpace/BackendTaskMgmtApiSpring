package org.jsr.mvc.taskmanagementapi.service;

import org.jsr.mvc.taskmanagementapi.dto.TaskCreateDto;
import org.jsr.mvc.taskmanagementapi.dto.TaskResponseDto;
import org.jsr.mvc.taskmanagementapi.entity.Task;
import org.jsr.mvc.taskmanagementapi.entity.User;
import org.jsr.mvc.taskmanagementapi.repo.TaskRepository;
import org.jsr.mvc.taskmanagementapi.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public TaskResponseDto createTask(TaskCreateDto dto) {

        User user = userRepository.findById(dto.userId()).orElseThrow(() -> new RuntimeException("User not found with this id"));

        Task task = Task.builder()
                .title(dto.title())
                .description(dto.description())
                .status(dto.status())
                .user(user)
                .build();

        Task savedTasks = taskRepository.save(task);

        return new TaskResponseDto(
                savedTasks.getId(),
                savedTasks.getTitle(),
                savedTasks.getDescription(),
                savedTasks.getStatus(),
                savedTasks.getUser().getId()
        );
    }

    public List<TaskResponseDto> getAllTasks() {
        List<Task> tasks = taskRepository.findAll();
        List<TaskResponseDto> responseList = new ArrayList<>();

        for (Task task : tasks) {
            TaskResponseDto dto = new TaskResponseDto(
                    task.getId(),
                    task.getTitle(),
                    task.getDescription(),
                    task.getStatus(),
                    task.getUser().getId()
            );
            responseList.add(dto);
        }

        return responseList;
    }

    public TaskResponseDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getUser().getId()
        );
    }

    public TaskResponseDto updateTask(Long id, TaskCreateDto dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));


        task.setTitle(dto.title());
        task.setDescription(dto.description());
        task.setStatus(dto.status());

        Task updatedTask = taskRepository.save(task);

        return new TaskResponseDto(
                updatedTask.getId(),
                updatedTask.getTitle(),
                updatedTask.getDescription(),
                updatedTask.getStatus(),
                updatedTask.getUser().getId()
        );

    }

    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }

        taskRepository.deleteById(id);

    }
}


