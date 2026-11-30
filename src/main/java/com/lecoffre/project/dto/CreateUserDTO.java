package com.lecoffre.project.dto;

import com.lecoffre.project.model.Role;

public record CreateUserDTO(Long id, String email, String password, Role role) {
}
