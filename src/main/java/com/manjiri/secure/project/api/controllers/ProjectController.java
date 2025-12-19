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

import com.manjiri.secure.project.api.dtos.ProjectRequestDto;
import com.manjiri.secure.project.api.dtos.ProjectResponseDto;
import com.manjiri.secure.project.api.dtos.ProjectUpdateDto;
import com.manjiri.secure.project.api.services.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
	
	private final ProjectService projectService;
	
	public ProjectController(ProjectService projectService) {
		this.projectService = projectService;
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
    public ResponseEntity<ProjectResponseDto> createProject(@RequestBody @Valid ProjectRequestDto projectRequestDto){
		ProjectResponseDto createdProject = projectService.createProject(projectRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
	}

	@PreAuthorize("hasRole('ADMIN')")    
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> updateProject(
            @PathVariable Long id,
            @RequestBody @Valid ProjectUpdateDto projectUpdateDto){
    	ProjectResponseDto updatedProject = projectService.updateProject(id,projectUpdateDto);
    	return ResponseEntity.status(HttpStatus.OK).body(updatedProject);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> getProjectById(@PathVariable Long id){
    	ProjectResponseDto project = projectService.getProjectById(id);
    	return ResponseEntity.status(HttpStatus.OK).body(project);
    }

    
    @GetMapping
    public ResponseEntity<Page<ProjectResponseDto>> getAllProjects(Pageable pageable){
    	Page<ProjectResponseDto> projects = projectService.getAllProjects(pageable);
    	return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
    	projectService.deleteProject(id);
    	return ResponseEntity.noContent().build();
    }

    
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<Page<ProjectResponseDto>> getProjectsByOwner(@PathVariable Long ownerId,Pageable pageable){
    	Page<ProjectResponseDto> projects = projectService.getProjectsByOwnerId(ownerId,pageable);
    	return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

}
