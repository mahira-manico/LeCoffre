package com.lecoffre.project.dto;

import com.lecoffre.project.model.Users;

public record SecretCreationDTO(Long id, Users users, String label, String value) {
}
