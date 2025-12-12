package com.manjiri.secure.project.api.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.RoleRequestDto;
import com.manjiri.secure.project.api.dtos.RoleResponseDto;

public interface RoleService {

	
    // Create a new role
    RoleResponseDto createRole(RoleRequestDto roleRequestDto);

    // Update a role
    RoleResponseDto updateRole(Long roleId, RoleRequestDto roleUpdateDto);

    // Get role by ID
    RoleResponseDto getRoleById(Long roleId);

    // Get all roles
    Page<RoleResponseDto> getAllRoles(Pageable pageable);

    // Delete a role
    void deleteRole(Long roleId);

    // Optional: get role by name
    RoleResponseDto getRoleByName(String roleName);
}
