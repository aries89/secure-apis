package com.manjiri.secure.project.api.services.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.manjiri.secure.project.api.dtos.ProjectRequestDto;
import com.manjiri.secure.project.api.dtos.ProjectResponseDto;
import com.manjiri.secure.project.api.dtos.ProjectUpdateDto;
import com.manjiri.secure.project.api.entities.Project;
import com.manjiri.secure.project.api.entities.User;
import com.manjiri.secure.project.api.exceptions.ProjectNotFoundException;
import com.manjiri.secure.project.api.exceptions.UserNotFoundException;
import com.manjiri.secure.project.api.mappers.ProjectMapper;
import com.manjiri.secure.project.api.repos.ProjectRepository;
import com.manjiri.secure.project.api.repos.UserRepository;
import com.manjiri.secure.project.api.services.ProjectService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

	private final ProjectMapper projectMapper;

	private final ProjectRepository projectRepo;

	private final UserRepository userRepo;

	public ProjectServiceImpl(ProjectMapper projectMapper, ProjectRepository projectRepo, UserRepository userRepo) {
		this.projectMapper = projectMapper;
		this.projectRepo = projectRepo;
		this.userRepo = userRepo;
	}

	@Override
	public ProjectResponseDto createProject(ProjectRequestDto projectRequestDto) {
		User user = userRepo.findById(projectRequestDto.getOwnerId())
				.orElseThrow(() -> new UserNotFoundException(projectRequestDto.getOwnerId()));
		Project project = projectMapper.toEntity(projectRequestDto);
		project.setOwner(user);
		project.getTasks().forEach(pt -> pt.setAssignedTo(user));
		return projectMapper.toDto(projectRepo.save(project));
	}

	@Override
	public ProjectResponseDto updateProject(Long projectId, ProjectUpdateDto projectUpdateDto) {
		Project project = projectRepo.findById(projectId).orElseThrow(() -> new ProjectNotFoundException(projectId));
		if (projectUpdateDto.getOwnerId() != null) {
			User newOwner = userRepo.findById(projectUpdateDto.getOwnerId())
					.orElseThrow(() -> new UserNotFoundException(projectUpdateDto.getOwnerId()));
			User oldProjectOwner = project.getOwner();
			if (!oldProjectOwner.equals(newOwner)) {
				project.setOwner(newOwner);
				if (projectUpdateDto.isReassignTasksToNewOwner()) {
					project.getTasks().stream().filter(
							pt -> pt.getAssignedTo().equals(oldProjectOwner))
							.forEach(pt -> pt.setAssignedTo(newOwner));
				}
			}
		}
		projectMapper.updateProjectFromDto(projectUpdateDto, project);
		projectRepo.save(project);
		return projectMapper.toDto(project);
	}

	@Override
	public ProjectResponseDto getProjectById(Long projectId) {
		Project project = projectRepo.findById(projectId).orElseThrow(() -> new ProjectNotFoundException(projectId));
		return projectMapper.toDto(project);
	}

	@Override
	public Page<ProjectResponseDto> getAllProjects(Pageable pageable) {
		Page<Project> projects = projectRepo.findAll(pageable);
		return projects.map(p -> projectMapper.toDto(p));
	}

	@Override
	public void deleteProject(Long projectId) {
		projectRepo.findById(projectId).orElseThrow(() -> new ProjectNotFoundException(projectId));
		projectRepo.deleteById(projectId);
	}

	@Override
	public List<ProjectResponseDto> getProjectsByOwnerId(Long ownerId) {
		User user = userRepo.findById(ownerId).orElseThrow(() -> new UserNotFoundException(ownerId));
		List<Project> projects = projectRepo.findByOwner(user);
		return projects.stream().map(p -> projectMapper.toDto(p)).toList();
	}

}
