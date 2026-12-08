package com.lecoffre.project.service;

import com.lecoffre.project.dto.LoginRequestDTO;
import com.lecoffre.project.dto.UserCreationRequestDTO;
import com.lecoffre.project.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class AuthentificationService {

    public UserResponse createUser(@Valid UserCreationRequestDTO requestDTO) {
    }

    public UserResponse createSession(@Valid LoginRequestDTO requestDTO) {
    }

    public UserResponse getUser(String password) {
    }
}
