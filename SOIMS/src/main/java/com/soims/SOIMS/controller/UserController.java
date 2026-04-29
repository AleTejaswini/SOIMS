package com.soims.SOIMS.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.soims.SOIMS.request.UserRequestDTO;
import com.soims.SOIMS.response.UserResponseDTO;
import com.soims.SOIMS.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/register")
	public UserResponseDTO registerUser(@Valid @RequestBody UserRequestDTO dto) {
		return userService.registerUser(dto);
	}

	@GetMapping("/{id}")
	public UserResponseDTO getUserById(@PathVariable Long id) {
		return userService.getUserById(id);
	}
}