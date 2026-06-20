package org.jsr.mvc.taskmanagementapi.repo;

import org.jsr.mvc.taskmanagementapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUserId(Long userId);
}
