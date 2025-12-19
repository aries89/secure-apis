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

import com.manjiri.secure.project.api.dtos.UserRequestDto;
import com.manjiri.secure.project.api.dtos.UserResponseDto;
import com.manjiri.secure.project.api.dtos.UserUpdateDto;
import com.manjiri.secure.project.api.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
	
    private final UserService userService;
    
    public UserController(UserService userService) {
    	this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<UserResponseDto> createUser(@RequestBody @Valid UserRequestDto userRequestDto) {
		UserResponseDto createdUser = userService.createUser(userRequestDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
	}

    @PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id,
			@RequestBody @Valid UserUpdateDto userUpdateDto) {
		UserResponseDto updatedUser = userService.updateUser(id, userUpdateDto);
		return ResponseEntity.status(HttpStatus.OK).body(updatedUser);
	}

    
	@GetMapping("/{id}")
	public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
		UserResponseDto user = userService.getUserById(id);
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

    
	@GetMapping
	public ResponseEntity<Page<UserResponseDto>> getAllUsers(Pageable pageable) {
		Page<UserResponseDto> users = userService.getAllUsers(pageable);
		return ResponseEntity.status(HttpStatus.OK).body(users);
	}

    @PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();
	}

	
	@GetMapping("/username/{username}")
	public ResponseEntity<UserResponseDto> getUserByUsername(@PathVariable String username) {
		UserResponseDto user = userService.getUserByUsername(username);
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

}
