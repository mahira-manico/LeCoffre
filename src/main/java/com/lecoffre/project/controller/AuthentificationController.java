package com.lecoffre.project.controller;
import com.lecoffre.project.dto.CreateUserDTO;
import com.lecoffre.project.dto.UserCreationRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthentificationController {

    private final AuthentificationService authenticationService;


    public AuthentificationController(AuthentificationService authentificationService){
        this.authentificationService=authentificationService;
    }

    @PostMapping("/register")
    public ResponseEntity<CreateUserDTO> createUser(@Valid @RequestBody UserCreationRequestDTO requestDTO){
        CreateUserDTO created=authentificationService.createUser(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/login")
    public ResponseEntity<LogUserDTO> createSession(@Valid @RequestBody LoginRequestDTO requestDTO){
        LogUserDTO created=authentificationService.createSession(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/logout")
    public ResponseEntity<LogoutAnswerDTO> createLogout(@Valid @RequestBody LogoutRequestDTO requestDTO){
        LogoutAnswerDTO created=authentificationService.logoutUser(requestDTO);
        return ResponseEntity.status(HttpStatus.OK).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserAnswerDTO> getUserById(@PathVariable Long id){
        return ResponseEntity.ok(authentificationService.getUserById(id));
    }

}

