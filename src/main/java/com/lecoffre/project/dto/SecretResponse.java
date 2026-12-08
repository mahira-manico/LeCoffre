package com.lecoffre.project.dto;

public record SecretResponse(
        Long id,
        String ownerEmail,
        String label,
        String value) {
}
