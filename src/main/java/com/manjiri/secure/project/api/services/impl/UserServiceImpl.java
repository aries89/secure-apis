package com.manjiri.secure.project.api.services.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.manjiri.secure.project.api.dtos.UserRequestDto;
import com.manjiri.secure.project.api.dtos.UserResponseDto;
import com.manjiri.secure.project.api.dtos.UserUpdateDto;
import com.manjiri.secure.project.api.entities.Role;
import com.manjiri.secure.project.api.entities.User;
import com.manjiri.secure.project.api.exceptions.RoleNotFoundException;
import com.manjiri.secure.project.api.exceptions.UserNotFoundException;
import com.manjiri.secure.project.api.mappers.UserMapper;
import com.manjiri.secure.project.api.repos.RoleRepository;
import com.manjiri.secure.project.api.repos.UserRepository;
import com.manjiri.secure.project.api.services.UserService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
	
	private final UserMapper userMapper;
	
	private final UserRepository userRepo;
	
	private final RoleRepository roleRepo;
	
	private final PasswordEncoder passwordEncoder;
	
	public UserServiceImpl(UserMapper userMapper, UserRepository userRepo, RoleRepository roleRepo,PasswordEncoder passwordEncoder) {
		this.userMapper = userMapper;
		this.userRepo = userRepo;
		this.roleRepo = roleRepo;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public UserResponseDto createUser(UserRequestDto userRequestDto) {
		List<Role> roles = roleRepo.findAllById(userRequestDto.getRoles());
		if(roles.isEmpty()) {
			throw new RoleNotFoundException(userRequestDto.getRoles());
		}
		User user = userMapper.toEntity(userRequestDto);
		user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
		user.addRoles(roles);
		User savedUser = userRepo.save(user);
		return userMapper.toDto(savedUser);
	}

	@Override
	public UserResponseDto updateUser(Long userId, UserUpdateDto userUpdateDto) {
		User user = userRepo.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
		userMapper.updateUserFromDto(userUpdateDto, user);
		if(userUpdateDto.getPassword() != null) {
			user.setPassword(passwordEncoder.encode(userUpdateDto.getPassword()));
		}
		if(userUpdateDto.getRoles() != null) {
			List<Role> newRoles = roleRepo.findAllById(userUpdateDto.getRoles());
			for(Role role: newRoles) {
				if(!user.hasRole(role)) {
					user.addRole(role);
				}
			}
		}
		User updatedUser = userRepo.save(user);
		return userMapper.toDto(updatedUser);
	}

	@Override
	public UserResponseDto getUserById(Long userId) {
		User user = userRepo.findById(userId).orElseThrow(() -> new UserNotFoundException(userId));
		return userMapper.toDto(user);
	}

	@Override
	public Page<UserResponseDto> getAllUsers(Pageable pageable) {
		Page<User> users = userRepo.findAll(pageable);
		return users.map(u -> userMapper.toDto(u));
	}

	@Override
	public void deleteUser(Long userId) {
		if(userRepo.existsById(userId)) {
			userRepo.deleteById(userId);
		}else {
			throw new UserNotFoundException(userId);
		}
	}

	@Override
	public UserResponseDto getUserByUsername(String username) {
		User user = userRepo.findByUsername(username).orElseThrow(() -> new UserNotFoundException(username));
		return userMapper.toDto(user);
	}

}
