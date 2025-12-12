package com.manjiri.secure.project.api.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.UserRequestDto;
import com.manjiri.secure.project.api.dtos.UserResponseDto;
import com.manjiri.secure.project.api.dtos.UserUpdateDto;

public interface UserService {
	
	  // Create a new user with roles and optionally projects/tasks
    UserResponseDto createUser(UserRequestDto userRequestDto);

    // Update an existing user (username, password, roles)
    UserResponseDto updateUser(Long userId, UserUpdateDto userUpdateDto);

    // Get user by ID
    UserResponseDto getUserById(Long userId);

    // Get all users
    Page<UserResponseDto> getAllUsers(Pageable pageable);

    // Delete a user (careful: do not delete projects/tasks if cascading is not desired)
    void deleteUser(Long userId);

    // Optional: find user by username
    UserResponseDto getUserByUsername(String username);

}
