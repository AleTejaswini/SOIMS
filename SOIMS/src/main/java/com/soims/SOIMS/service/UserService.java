package com.soims.SOIMS.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.soims.SOIMS.entity.Role;
import com.soims.SOIMS.entity.User;
import com.soims.SOIMS.exceptions.BadRequestException;
import com.soims.SOIMS.exceptions.ResourceNotFoundException;
import com.soims.SOIMS.mapper.UserMapper;
import com.soims.SOIMS.repository.RoleRepository;
import com.soims.SOIMS.repository.UserRepository;
import com.soims.SOIMS.request.UserRequestDTO;
import com.soims.SOIMS.response.UserResponseDTO;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private UserMapper userMapper;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Transactional
	public UserResponseDTO registerUser(UserRequestDTO dto) {

		if (userRepository.existsByUsername(dto.getUsername())) {
			throw new BadRequestException("Username already exists");
		}

		if (userRepository.existsByEmail(dto.getEmail())) {
			throw new BadRequestException("Email already exists");
		}

		Role role = roleRepository.findById(dto.getRoleId())
				.orElseThrow(() -> new ResourceNotFoundException("Role not found"));

		User user = userMapper.toEntity(dto);

		user.setRole(role);
		user.setPassword(passwordEncoder.encode(dto.getPassword()));

		user.setCreatedAt(LocalDateTime.now());
		user.setUpdatedAt(LocalDateTime.now());

		return userMapper.toDTO(userRepository.save(user));
	}

	public UserResponseDTO getUserById(Long id) {

		User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		return userMapper.toDTO(user);
	}

	public User getUserEntity(Long id) {

		return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
	}
}
