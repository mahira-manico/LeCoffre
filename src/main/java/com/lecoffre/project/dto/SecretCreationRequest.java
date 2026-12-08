package com.lecoffre.project.dto;

import com.lecoffre.project.model.Users;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SecretCreationRequest(

        @NotNull(message = "un propriétaire est requis")
        Users users,

        @NotBlank(message = "Le nom du secret est requis")
        @Size(max = 100, message = "le nom ne doit pas être supérieur à 100 caractères")
        String label,

        @NotBlank(message = "Une valeur est requise")
        String value) {
}
