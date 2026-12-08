package com.lecoffre.project.controller;
import com.lecoffre.project.dto.SecretCreationDTO;
import com.lecoffre.project.dto.SecretCreationRequest;
import com.lecoffre.project.dto.UpdateSecretRequest;
import com.lecoffre.project.service.AuthentificationService;
import com.lecoffre.project.service.SecretService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@EnableMethodSecurity
@RequestMapping("/api/secrets")
public class SecretsController {

    private final SecretService secretService;

    public SecretsController(SecretService secretService){
        this.secretService=secretService;
    }

    @PostMapping("/api/secrets")
    public ResponseEntity<SecretCreationDTO> createSecret(@Valid @RequestBody SecretCreationRequest request, Authentication authentication){
        SecretCreationDTO creationDTO=secretService.createSecret(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(creationDTO);
    }

    @GetMapping("/api/secrets")
    public ResponseEntity<List<SecretCreationDTO>> getAllSecrets(Authentication authentication){
        return ResponseEntity.ok(secretService.getAllSecretShared(authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SecretCreationDTO> getSecretById(@PathVariable Long id, Authentication authentication){
        return ResponseEntity.ok(secretService.getSecretById(id, authentication.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SecretCreationDTO> updateSecret(@PathVariable Long id, @Valid @RequestBody UpdateSecretRequest request, Authentication authentication){
        SecretCreationDTO updated=secretService.updateSecret(id, request, authentication.getName());
        return ResponseEntity.ok(updated);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletedSecret(@PathVariable Long id, Authentication authentication){
        secretService.deleteSecret(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
