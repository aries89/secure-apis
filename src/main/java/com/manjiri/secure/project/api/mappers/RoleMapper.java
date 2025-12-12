package com.manjiri.secure.project.api.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.manjiri.secure.project.api.dtos.RoleRequestDto;
import com.manjiri.secure.project.api.dtos.RoleResponseDto;
import com.manjiri.secure.project.api.entities.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
	
	@Mapping(target = "id", ignore = true)
	Role toEntity(RoleRequestDto roleRequest);
	
	RoleResponseDto toDto(Role role);
	
	@Mapping(target = "id", ignore = true)
	void updateRoleFromDto(RoleRequestDto updateDto,@MappingTarget Role role);
	
	

}
