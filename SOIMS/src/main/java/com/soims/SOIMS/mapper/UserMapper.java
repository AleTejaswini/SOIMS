package com.soims.SOIMS.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.soims.SOIMS.entity.User;
import com.soims.SOIMS.request.UserRequestDTO;
import com.soims.SOIMS.response.UserResponseDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "createdAt", ignore = true)
	@Mapping(target = "updatedAt", ignore = true)
	@Mapping(target = "role", ignore = true)
	User toEntity(UserRequestDTO dto);

	@Mapping(target = "roleName", source = "role.name")
	UserResponseDTO toDTO(User user);
}