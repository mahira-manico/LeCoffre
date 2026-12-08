package com.lecoffre.project.controller;
import com.lecoffre.project.dto.UserResponse;
import com.lecoffre.project.dto.LoginRequest;
import com.lecoffre.project.dto.UserCreationRequest;
import com.lecoffre.project.service.AuthentificationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class AuthentificationController {

    private final AuthentificationService authentificationService;


    public AuthentificationController(AuthentificationService authentificationService){
        this.authentificationService=authentificationService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreationRequest requestDTO){
        UserResponse created=authentificationService.createUser(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> createSession(@Valid @RequestBody LoginRequest requestDTO){
        UserResponse created=authentificationService.createSession(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getUserProfile(@AuthenticationPrincipal UserDetails userDetails){
        String password = userDetails.getPassword();
        UserResponse userResponse =authentificationService.getUser(password);
        return ResponseEntity.ok(userResponse);

    }

}

