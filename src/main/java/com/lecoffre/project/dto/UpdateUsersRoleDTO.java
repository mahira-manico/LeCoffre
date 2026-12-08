package com.lecoffre.project.dto;
import com.lecoffre.project.model.Role;
import jakarta.validation.constraints.NotNull;

public record UpdateUsersRoleDTO(
        @NotNull(message = "Le rôle est obligatoire")
        Role role
) {}
