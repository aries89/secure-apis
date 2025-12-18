package com.manjiri.secure.project.api.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.ProjectRequestDto;
import com.manjiri.secure.project.api.dtos.ProjectResponseDto;
import com.manjiri.secure.project.api.dtos.ProjectUpdateDto;

public interface ProjectService {
	
	 
    ProjectResponseDto createProject(ProjectRequestDto projectRequestDto);

    
    ProjectResponseDto updateProject(Long projectId, ProjectUpdateDto projectUpdateDto);

    
    ProjectResponseDto getProjectById(Long projectId);

    
    Page<ProjectResponseDto> getAllProjects(Pageable pageable);

    
    void deleteProject(Long projectId);

    
    Page<ProjectResponseDto> getProjectsByOwnerId(Long ownerId,Pageable pageable);

}
