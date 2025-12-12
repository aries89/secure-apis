package com.manjiri.secure.project.api.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.ProjectRequestDto;
import com.manjiri.secure.project.api.dtos.ProjectResponseDto;
import com.manjiri.secure.project.api.dtos.ProjectUpdateDto;

public interface ProjectService {
	
	 // Create a new project with optional nested tasks
    ProjectResponseDto createProject(ProjectRequestDto projectRequestDto);

    // Update project details and optionally tasks
    ProjectResponseDto updateProject(Long projectId, ProjectUpdateDto projectUpdateDto);

    // Get project by ID
    ProjectResponseDto getProjectById(Long projectId);

    // Get all projects
    Page<ProjectResponseDto> getAllProjects(Pageable pageable);

    // Delete a project
    void deleteProject(Long projectId);

    // Optional: get all projects for a given user
    List<ProjectResponseDto> getProjectsByOwnerId(Long ownerId);

}
