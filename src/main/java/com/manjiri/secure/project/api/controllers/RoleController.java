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

import com.manjiri.secure.project.api.dtos.RoleRequestDto;
import com.manjiri.secure.project.api.dtos.RoleResponseDto;
import com.manjiri.secure.project.api.services.RoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

	private final RoleService roleService;

	public RoleController(RoleService roleService) {
		this.roleService = roleService;
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<RoleResponseDto> createRole(@RequestBody @Valid RoleRequestDto roleRequestDto) {
		RoleResponseDto createdRole = roleService.createRole(roleRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdRole);
	}

	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<RoleResponseDto> updateRole(@PathVariable Long id, @RequestBody @Valid RoleRequestDto roleUpdateDto) {
		RoleResponseDto updatedRole = roleService.updateRole(id, roleUpdateDto);
		return ResponseEntity.status(HttpStatus.OK).body(updatedRole);
	}

	
	@GetMapping("/{id}")
	public ResponseEntity<RoleResponseDto> getRoleById(@PathVariable Long id){
		RoleResponseDto role = roleService.getRoleById(id);
		return ResponseEntity.status(HttpStatus.OK).body(role);
	}

	
	@GetMapping
	public ResponseEntity<Page<RoleResponseDto>> getAllRoles(Pageable pageable){
		Page<RoleResponseDto> roles = roleService.getAllRoles(pageable);
		return ResponseEntity.status(HttpStatus.OK).body(roles);
	}

	@PreAuthorize("hasRole('ADMIN')")	
	@DeleteMapping("/{id}")
	ResponseEntity<Void> deleteRole(@PathVariable Long id){
		roleService.deleteRole(id);
		return ResponseEntity.noContent().build();
	}

	
	@GetMapping("/name/{name}")
	ResponseEntity<RoleResponseDto> getRoleByName(@PathVariable String name){
		RoleResponseDto role = roleService.getRoleByName(name);
		return ResponseEntity.status(HttpStatus.OK).body(role);
	}

}
