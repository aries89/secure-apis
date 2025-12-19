package com.manjiri.secure.project.api.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manjiri.secure.project.api.dtos.TaskRequestDto;
import com.manjiri.secure.project.api.dtos.TaskResponseDto;
import com.manjiri.secure.project.api.dtos.TaskUpdateDto;
import com.manjiri.secure.project.api.services.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

	private final TaskService taskService;

	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<TaskResponseDto> createTask(@RequestBody @Valid TaskRequestDto taskRequestDto) {
		TaskResponseDto createdTask = taskService.createTask(taskRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);

	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<TaskResponseDto> updateTask(@PathVariable Long id,
			@RequestBody @Valid TaskUpdateDto taskUpdateDto) {
		TaskResponseDto updatedTask = taskService.updateTask(id, taskUpdateDto);
		return ResponseEntity.status(HttpStatus.OK).body(updatedTask);

	}

	@GetMapping("/{id}")
	public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id) {
		TaskResponseDto task = taskService.getTaskById(id);
		return ResponseEntity.status(HttpStatus.OK).body(task);

	}

	@GetMapping
	public ResponseEntity<Page<TaskResponseDto>> getAllTasks(Pageable pageable) {
		Page<TaskResponseDto> tasks = taskService.getAllTasks(pageable);
		return ResponseEntity.status(HttpStatus.OK).body(tasks);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
		taskService.deleteTask(id);
		return ResponseEntity.noContent().build();
	}

	
	@GetMapping("/project/{projectId}")
	public ResponseEntity<Page<TaskResponseDto>> getTasksByProject(@PathVariable Long projectId, Pageable pageable) {
		Page<TaskResponseDto> tasksByProject = taskService.getTasksByProjectId(projectId, pageable);
		return ResponseEntity.status(HttpStatus.OK).body(tasksByProject);

	}

	
	@GetMapping("/user/{userId}")
	public ResponseEntity<Page<TaskResponseDto>> getTasksByUser(@PathVariable Long userId, Pageable pageable) {
		Page<TaskResponseDto> tasksByUserId = taskService.getTasksByAssignedToId(userId, pageable);
		return ResponseEntity.status(HttpStatus.OK).body(tasksByUserId);

	}

}
