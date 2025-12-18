package com.manjiri.secure.project.api.services.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.manjiri.secure.project.api.dtos.TaskRequestDto;
import com.manjiri.secure.project.api.dtos.TaskResponseDto;
import com.manjiri.secure.project.api.dtos.TaskUpdateDto;
import com.manjiri.secure.project.api.entities.Project;
import com.manjiri.secure.project.api.entities.Task;
import com.manjiri.secure.project.api.entities.User;
import com.manjiri.secure.project.api.exceptions.ProjectNotFoundException;
import com.manjiri.secure.project.api.exceptions.TaskNotFoundException;
import com.manjiri.secure.project.api.exceptions.UserNotFoundException;
import com.manjiri.secure.project.api.mappers.TaskMapper;
import com.manjiri.secure.project.api.repos.ProjectRepository;
import com.manjiri.secure.project.api.repos.TaskRepository;
import com.manjiri.secure.project.api.repos.UserRepository;
import com.manjiri.secure.project.api.services.TaskService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TaskServiceImpl implements TaskService {

	private final TaskRepository taskRepo;

	private final TaskMapper taskMapper;

	private final ProjectRepository projectRepo;

	private final UserRepository userRepo;

	public TaskServiceImpl(TaskRepository taskRepo, TaskMapper taskMapper, ProjectRepository projectRepo,
			UserRepository userRepo) {
		this.taskMapper = taskMapper;
		this.taskRepo = taskRepo;
		this.userRepo = userRepo;
		this.projectRepo = projectRepo;
	}

	@Override
	public TaskResponseDto createTask(TaskRequestDto taskRequestDto) {
		Project project = checkIfProjectExists(taskRequestDto.getProjectId());
		User user = checkIfUserExists(taskRequestDto.getAssignedToId());
		Task task = taskMapper.toEntity(taskRequestDto);
		task.setAssignedTo(user);
		task.setProject(project);
		return taskMapper.toDto(taskRepo.save(task));
	}

	@Override
	public TaskResponseDto updateTask(Long taskId, TaskUpdateDto taskUpdateDto) {
		Task task = taskRepo.findById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
		if(taskUpdateDto.getProjectId() != null) {
			task.setProject(checkIfProjectExists(taskUpdateDto.getProjectId()));
		}
		if(taskUpdateDto.getAssignedToId() != null) {
			task.setAssignedTo(checkIfUserExists(taskUpdateDto.getAssignedToId()));
		}
		taskMapper.updateTaskFromDto(taskUpdateDto, task);
		taskRepo.save(task);
		return taskMapper.toDto(task);
	}

	@Override
	public TaskResponseDto getTaskById(Long taskId) {
		Task task = taskRepo.findById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
		return taskMapper.toDto(task);
	}

	@Override
	public Page<TaskResponseDto> getAllTasks(Pageable pageable) {
		Page<Task> tasks = taskRepo.findAll(pageable);
		return tasks.map(t -> taskMapper.toDto(t));
	}

	@Override
	public void deleteTask(Long taskId) {
		taskRepo.findById(taskId).orElseThrow(() -> new TaskNotFoundException(taskId));
		taskRepo.deleteById(taskId);

	}

	@Override
	public Page<TaskResponseDto> getTasksByProjectId(Long projectId,Pageable pageable) {
		if(!projectRepo.existsById(projectId)) {
			throw new ProjectNotFoundException(projectId);
		}
		Page<Task> tasks = taskRepo.findByProjectId(projectId,pageable);
		return tasks.map(t -> taskMapper.toDto(t));
	}

	@Override
	public Page<TaskResponseDto> getTasksByAssignedToId(Long userId,Pageable pageable) {
		if(!userRepo.existsById(userId)) {
			throw new UserNotFoundException(userId);
		}
		Page<Task> tasks = taskRepo.findByAssignedToId(userId,pageable);
		return tasks.map(t -> taskMapper.toDto(t));
	}
	
	private Project checkIfProjectExists(Long projectId) {
		return projectRepo.findById(projectId)
				.orElseThrow(() -> new ProjectNotFoundException(projectId));
		
	}
	
	private User checkIfUserExists(Long userId) {
		return userRepo.findById(userId)
				.orElseThrow(() -> new UserNotFoundException(userId));
		
	}

}
