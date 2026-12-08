package com.lecoffre.project.dto;

import com.lecoffre.project.model.Role;

public record UserResponse(
        Long id,
        String email,
        Role role
) {}
