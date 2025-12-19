package com.manjiri.secure.project.api.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.manjiri.secure.project.api.dtos.UserRequestDto;
import com.manjiri.secure.project.api.dtos.UserResponseDto;
import com.manjiri.secure.project.api.dtos.UserUpdateDto;
import com.manjiri.secure.project.api.entities.User;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,uses = {ProjectMapper.class,RoleMapper.class,TaskMapper.class})
public interface UserMapper {
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "active", expression = "java(Boolean.TRUE)")
	@Mapping(target = "roles", ignore = true)
	@Mapping(target = "projects", ignore = true)
	@Mapping(target = "tasks", ignore = true)
	User toEntity(UserRequestDto requestDto);
	
	UserResponseDto toDto(User user);
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "roles", ignore = true)
	@Mapping(target = "projects", ignore = true)
	@Mapping(target = "tasks", ignore = true)
	void updateUserFromDto(UserUpdateDto updateDto,@MappingTarget User user);

}
