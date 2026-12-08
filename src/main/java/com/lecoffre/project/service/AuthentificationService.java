package com.lecoffre.project.service;

import com.lecoffre.project.dto.LoginRequest;
import com.lecoffre.project.dto.UserCreationRequest;
import com.lecoffre.project.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class AuthentificationService {

    public UserResponse createUser(@Valid UserCreationRequest requestDTO) {
    }

    public UserResponse createSession(@Valid LoginRequest requestDTO) {
    }

    public UserResponse getUser(String password) {
    }
}
