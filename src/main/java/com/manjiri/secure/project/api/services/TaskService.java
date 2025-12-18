package com.manjiri.secure.project.api.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.TaskRequestDto;
import com.manjiri.secure.project.api.dtos.TaskResponseDto;
import com.manjiri.secure.project.api.dtos.TaskUpdateDto;

public interface TaskService {
	
	 
    TaskResponseDto createTask(TaskRequestDto taskRequestDto);

    
    TaskResponseDto updateTask(Long taskId, TaskUpdateDto taskUpdateDto);

    
    TaskResponseDto getTaskById(Long taskId);

    
    Page<TaskResponseDto> getAllTasks(Pageable pageable);

    
    void deleteTask(Long taskId);

    
    Page<TaskResponseDto> getTasksByProjectId(Long projectId,Pageable pageable);

    
    Page<TaskResponseDto> getTasksByAssignedToId(Long userId,Pageable pageable);

}
