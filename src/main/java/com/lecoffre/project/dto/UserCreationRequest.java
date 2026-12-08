package com.lecoffre.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserCreationRequest(

        @NotBlank(message = "L'email est obligatoire !")
        @Email(regexp = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$", message = "Le format d'email est invalide")
        @Size(max = 255, message = "L'email ne doit pas avoir plus de 255 caractères !")
        String email,

        @NotBlank(message = "Le mot de passe est obligatoire !")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$",
                message = "Le mot de passe doit inclure des majuscules, des minuscules, un nombre et un caractère spécial"
        )
        @Size(min = 12, max = 255, message = "Le mot de passe ne peut pas être supérieur à 255 caractères !")
        String password,

        @NotBlank(message = "Veuillez confirmer le mot de passe")
        String confirmPassword
 ) {}
