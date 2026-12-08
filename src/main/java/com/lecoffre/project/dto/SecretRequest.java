package com.lecoffre.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record SecretRequest(

        @NotBlank(message = "Le nom du secret est requis")
        @Size(min = 5, max = 100, message = "le nom ne doit pas être supérieur à 100 caractères")
        String label,

        @NotBlank(message = "Une valeur est requise")
        String value
) {}
