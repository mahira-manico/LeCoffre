package com.lecoffre.project.controller;
import com.lecoffre.project.dto.SecretResponse;
import com.lecoffre.project.dto.SecretRequest;
import com.lecoffre.project.service.SecretService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/secrets")
public class SecretsController {

    private final SecretService secretService;

    public SecretsController(SecretService secretService){
        this.secretService=secretService;
    }

    @PostMapping
    public ResponseEntity<SecretResponse> createSecret(@Valid @RequestBody SecretRequest request, Authentication authentication){
        SecretResponse creationDTO=secretService.createSecret(request, authentication.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(creationDTO);
    }

    @GetMapping
    public ResponseEntity<List<SecretResponse>> getAllSecrets(Authentication authentication){
        return ResponseEntity.ok(secretService.getAllSecretShared(authentication.getName()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SecretResponse> getSecretById(@PathVariable Long id, Authentication authentication){
        return ResponseEntity.ok(secretService.getSecretById(id, authentication.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SecretResponse> updateSecret(@PathVariable Long id, @Valid @RequestBody SecretRequest request, Authentication authentication){
        SecretResponse updated=secretService.updateSecret(id, request, authentication.getName());
        return ResponseEntity.ok(updated);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletedSecret(@PathVariable Long id, Authentication authentication){
        secretService.deleteSecret(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
