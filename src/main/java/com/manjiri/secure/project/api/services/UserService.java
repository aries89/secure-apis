package com.manjiri.secure.project.api.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.manjiri.secure.project.api.dtos.UserRequestDto;
import com.manjiri.secure.project.api.dtos.UserResponseDto;
import com.manjiri.secure.project.api.dtos.UserUpdateDto;

public interface UserService {
	
	  
    UserResponseDto createUser(UserRequestDto userRequestDto);

    
    UserResponseDto updateUser(Long userId, UserUpdateDto userUpdateDto);

   
    UserResponseDto getUserById(Long userId);

    
    Page<UserResponseDto> getAllUsers(Pageable pageable);

    
    void deleteUser(Long userId);

    
    UserResponseDto getUserByUsername(String username);

}
