package com.manjiri.secure.project.api.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.RoleRequestDto;
import com.manjiri.secure.project.api.dtos.RoleResponseDto;

public interface RoleService {

	
   
    RoleResponseDto createRole(RoleRequestDto roleRequestDto);

    
    RoleResponseDto updateRole(Long roleId, RoleRequestDto roleUpdateDto);

    
    RoleResponseDto getRoleById(Long roleId);

    
    Page<RoleResponseDto> getAllRoles(Pageable pageable);

    
    void deleteRole(Long roleId);

    
    RoleResponseDto getRoleByName(String roleName);
}
