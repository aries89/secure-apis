package com.manjiri.secure.project.api.mappers;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.manjiri.secure.project.api.dtos.ProjectRequestDto;
import com.manjiri.secure.project.api.dtos.ProjectResponseDto;
import com.manjiri.secure.project.api.dtos.ProjectUpdateDto;
import com.manjiri.secure.project.api.entities.Project;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE, uses = TaskMapper.class)
public interface ProjectMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "owner", ignore = true)
	Project toEntity(ProjectRequestDto requestDto);

	@Mapping(target = "username", ignore = true)
	ProjectResponseDto toDto(Project project);
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "owner", ignore = true)
	@Mapping(target = "tasks", ignore = true)
	void updateProjectFromDto(ProjectUpdateDto updateDto,@MappingTarget Project project);
	
	@AfterMapping
    default void linkOrder(@MappingTarget Project project) {
        if (project.getTasks() != null) {
        	project.getTasks().forEach(t -> t.setProject(project));
        }
    }

}
