package com.manjiri.secure.project.api.services.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.manjiri.secure.project.api.dtos.RoleRequestDto;
import com.manjiri.secure.project.api.dtos.RoleResponseDto;
import com.manjiri.secure.project.api.entities.Role;
import com.manjiri.secure.project.api.exceptions.RoleAlreadyExistsException;
import com.manjiri.secure.project.api.exceptions.RoleInUseException;
import com.manjiri.secure.project.api.exceptions.RoleNotFoundException;
import com.manjiri.secure.project.api.mappers.RoleMapper;
import com.manjiri.secure.project.api.repos.RoleRepository;
import com.manjiri.secure.project.api.repos.UserRepository;
import com.manjiri.secure.project.api.services.RoleService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

	private final RoleMapper roleMapper;

	private final RoleRepository roleRepo;

	private final UserRepository userRepo;

	public RoleServiceImpl(RoleMapper roleMapper, RoleRepository roleRepo, UserRepository userRepo) {
		this.roleMapper = roleMapper;
		this.roleRepo = roleRepo;
		this.userRepo = userRepo;
	}

	@Override
	public RoleResponseDto createRole(RoleRequestDto roleRequestDto) {
		checkIfRoleExists(roleRequestDto.getName());
		Role role = roleRepo.save(roleMapper.toEntity(roleRequestDto));
		return roleMapper.toDto(role);
	}

	@Override
	public RoleResponseDto updateRole(Long roleId, RoleRequestDto roleUpdateDto) {
		checkIfRoleExists(roleUpdateDto.getName(),roleId);
		Role role = roleRepo.findById(roleId).orElseThrow(() -> new RoleNotFoundException(roleId));
		roleMapper.updateRoleFromDto(roleUpdateDto, role);
		Role updatedRole = roleRepo.save(role);
		return roleMapper.toDto(updatedRole);
	}

	@Override
	public RoleResponseDto getRoleById(Long roleId) {
		Role role = roleRepo.findById(roleId).orElseThrow(() -> new RoleNotFoundException(roleId));
		return roleMapper.toDto(role);
	}

	@Override
	public Page<RoleResponseDto> getAllRoles(Pageable pageable) {
		Page<Role> roles = roleRepo.findAll(pageable);
		return roles.map(r -> roleMapper.toDto(r));
	}

	@Override
	public void deleteRole(Long roleId) {
		if (roleRepo.existsById(roleId)) {
			if (userRepo.findByRoles_Id(roleId).isEmpty()) {
				roleRepo.deleteById(roleId);
			} else {
				throw new RoleInUseException(roleId);
			}
		} else {
			throw new RoleNotFoundException(roleId);
		}

	}

	@Override
	public RoleResponseDto getRoleByName(String roleName) {
		Role role = roleRepo.findByName(roleName).orElseThrow(() -> new RoleNotFoundException(roleName));
		return roleMapper.toDto(role);
	}

	private void checkIfRoleExists(String name) {
		if (roleRepo.findByName(name).isPresent()) {
			throw new RoleAlreadyExistsException(name);
		}
	}

	private void checkIfRoleExists(String name, Long roleId) {
		roleRepo.findByName(name).ifPresent(r -> {
			if (!r.getId().equals(roleId)) {
				throw new RoleAlreadyExistsException(name);
			}
		});
	}

}
