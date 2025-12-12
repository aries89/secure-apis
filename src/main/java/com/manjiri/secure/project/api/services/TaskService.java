package com.manjiri.secure.project.api.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.TaskRequestDto;
import com.manjiri.secure.project.api.dtos.TaskResponseDto;
import com.manjiri.secure.project.api.dtos.TaskUpdateDto;

public interface TaskService {
	
	 // Create a new task (assigned to project and user)
    TaskResponseDto createTask(TaskRequestDto taskRequestDto);

    // Update a task (title, description, assignedTo)
    TaskResponseDto updateTask(Long taskId, TaskUpdateDto taskUpdateDto);

    // Get task by ID
    TaskResponseDto getTaskById(Long taskId);

    // Get all tasks
    Page<TaskResponseDto> getAllTasks(Pageable pageable);

    // Delete a task
    void deleteTask(Long taskId);

    // Optional: get tasks by project
    List<TaskResponseDto> getTasksByProjectId(Long projectId);

    // Optional: get tasks by assigned user
    List<TaskResponseDto> getTasksByAssignedToId(Long userId);

}
