package com.manjiri.secure.project.api.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.manjiri.secure.project.api.dtos.TaskNestedDto;
import com.manjiri.secure.project.api.dtos.TaskRequestDto;
import com.manjiri.secure.project.api.dtos.TaskResponseDto;
import com.manjiri.secure.project.api.dtos.TaskUpdateDto;
import com.manjiri.secure.project.api.entities.Task;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TaskMapper {
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "assignedTo", ignore = true)
	@Mapping(target = "project", ignore = true)
	Task toEntity(TaskRequestDto requestDto);
	
	@Mapping(target = "assignedTo", ignore = true)
	@Mapping(target = "projectName", ignore = true)
	TaskResponseDto toDto(Task task);
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "assignedTo", ignore = true)
	@Mapping(target = "project", ignore = true)
	void updateTaskFromDto(TaskUpdateDto updateDto, @MappingTarget Task task);
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "assignedTo", ignore = true)
	@Mapping(target = "project", ignore = true)
	Task toEntity(TaskNestedDto nestedDto);

}
