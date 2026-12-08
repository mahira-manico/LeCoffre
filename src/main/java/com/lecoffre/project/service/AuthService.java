package com.lecoffre.project.service;

import com.lecoffre.project.dto.UserCreationRequest;
import com.lecoffre.project.dto.UserResponse;
import com.lecoffre.project.model.Role;
import com.lecoffre.project.model.Users;
import com.lecoffre.project.repository.UsersRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(@Valid UserCreationRequest request) {
        if(!request.password().equals(request.confirmPassword())){
            throw new IllegalArgumentException("Les mots de passes ne sont pas identiques");
        }

        Users newUser=new Users(
                request.email(),
                passwordEncoder.encode(request.password()),
                Role.MEMBER
        );

        Users savedUser=usersRepository.save(newUser);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }

    public UserResponse getUserByEmail(String email) {
        Users users=usersRepository.findByEmail(email)
                .orElseThrow(()->new RuntimeException("Utilisateur inexistant"));
        return new UserResponse(
                users.getId(),
                users.getEmail(),
                users.getRole()
        );
    }
}
