package com.lecoffre.project.controller;
import com.lecoffre.project.dto.SecretCreationDTO;
import com.lecoffre.project.dto.SecretCreationRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<SecretCreationDTO> createSecret(@Valid @RequestBody SecretCreationRequest request){
        SecretCreationDTO creationDTO=secretService.createSecret(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creationDTO);
    }

    @GetMapping("/api/secrets")
    public ResponseEntity<List<SecretCreationDTO>> getAllSecrets(){
        return ResponseEntity.ok(secretService.getAllSecretShared());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SecretCreationDTO> getSecretById(@PathVariable Long id){
        return ResponseEntity.ok(secretService.getSecretById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SecretCreationDTO> updateSecret(@PathVariable Long id, @Valid @RequestBody SecretCreationRequest request){
        SecretCreationDTO updated=secretService.updateSecret(id, request);
        return ResponseEntity.ok(updated);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletedSecret(@PathVariable Long id){
        secretService.deleteSecret(id);
        return ResponseEntity.noContent().build();
    }
}
