package com.lecoffre.project.controller;
import com.lecoffre.project.dto.CreateUserDTO;
import com.lecoffre.project.dto.LoginRequestDTO;
import com.lecoffre.project.dto.UserCreationRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@EnableMethodSecurity
@RequestMapping("/api/user")
public class AuthentificationController {

    private final AuthentificationService authentificationService;


    public AuthentificationController(AuthentificationService authentificationService){
        this.authentificationService=authentificationService;
    }

    @PostMapping("/register")
    public ResponseEntity<CreateUserDTO> createUser(@Valid @RequestBody UserCreationRequestDTO requestDTO){
        CreateUserDTO created=authentificationService.createUser(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/login")
    public ResponseEntity<CreateUserDTO> createSession(@Valid @RequestBody LoginRequestDTO requestDTO){
        CreateUserDTO created=authentificationService.createSession(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/me")
    public ResponseEntity<CreateUserDTO> getUserProfile(@AuthenticationPrincipal UserDetails userDetails){
        String password = userDetails.getPassword();
        CreateUserDTO createUserDTO=authentificationService.getUser(password);
        return ResponseEntity.ok(createUserDTO);

    }

}

