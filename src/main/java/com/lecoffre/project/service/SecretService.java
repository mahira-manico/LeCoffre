package com.lecoffre.project.service;

import com.lecoffre.project.dto.SecretResponse;
import com.lecoffre.project.dto.SecretRequest;
import com.lecoffre.project.model.*;
import com.lecoffre.project.repository.AccessLogRepository;
import com.lecoffre.project.repository.SecretRepository;
import com.lecoffre.project.repository.ShareRepository;
import com.lecoffre.project.repository.UsersRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Stream;

@Service
public class SecretService {

    private final SecretRepository secretRepository;
    private final UsersRepository usersRepository;
    private final ShareRepository shareRepository;
    private final AccessLogRepository accessLogRepository;

    public SecretService(
            SecretRepository secretRepository,
            UsersRepository usersRepository,
            ShareRepository shareRepository,
            AccessLogRepository accessLogRepository) {
        this.secretRepository = secretRepository;
        this.usersRepository = usersRepository;
        this.shareRepository = shareRepository;
        this.accessLogRepository = accessLogRepository;
    }

    @Transactional
    public SecretResponse createSecret(SecretRequest request, String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Secret newSecret = new Secret(
                currentUser,
                request.label(),
                request.value()
        );
        Secret savedSecret = secretRepository.save(newSecret);

        return new SecretResponse(
                savedSecret.getId(),
                savedSecret.getUsers().getEmail(),
                savedSecret.getLabel(),
                savedSecret.getValue()
        );
    }

    public List<SecretResponse> getAllSecretShared(String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        List<Secret> secrets = secretRepository.findByUsers(currentUser);
        List<Secret> sharedSecrets = shareRepository.findByUsers(currentUser)
                .stream()
                .map(Share::getSecret)
                .toList();

        return Stream.concat(secrets.stream(), sharedSecrets.stream())
                .distinct()
                .map(s -> new SecretResponse(
                        s.getId(),
                        s.getUsers().getEmail(),
                        s.getLabel(),
                        s.getValue()
                ))
                .toList();
    }

    @Transactional
    public SecretResponse getSecretById(Long id, String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Secret targetSecret = secretRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secret introuvable"));

        boolean isOwner = targetSecret.getUsers().getId().equals(currentUser.getId());
        boolean isSharedWithUser = shareRepository.existsBySecretAndUsers(targetSecret, currentUser);

        if (!isOwner && !isSharedWithUser) {
            accessLogRepository.save(new AccessLog(currentUser, targetSecret, Result.DENIED));
            throw new AccessDeniedException("Vous n'avez pas accès à ce secret");
        }

        accessLogRepository.save(new AccessLog(currentUser, targetSecret, Result.SUCCESS));

        return new SecretResponse(
                targetSecret.getId(),
                targetSecret.getUsers().getEmail(),
                targetSecret.getLabel(),
                targetSecret.getValue()
        );
    }

    @Transactional
    public SecretResponse updateSecret(Long id, @Valid SecretRequest request, String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Secret targetSecret = secretRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secret introuvable"));

        boolean isOwner = targetSecret.getUsers().getId().equals(currentUser.getId());
        if (!isOwner) {
            accessLogRepository.save(new AccessLog(currentUser, targetSecret, Result.DENIED));
            throw new AccessDeniedException("Seul le propriétaire peut modifier ce secret");
        }

        targetSecret.setLabel(request.label());
        targetSecret.setValue(request.value());
        Secret savedSecret = secretRepository.save(targetSecret);

        return new SecretResponse(
                savedSecret.getId(),
                savedSecret.getUsers().getEmail(),
                savedSecret.getLabel(),
                savedSecret.getValue()
        );
    }

    @Transactional
    public void deleteSecret(Long id, String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Secret targetSecret = secretRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secret introuvable"));

        boolean isOwner = targetSecret.getUsers().getId().equals(currentUser.getId());
        if (!isOwner) {
            accessLogRepository.save(new AccessLog(currentUser, targetSecret, Result.DENIED));
            throw new AccessDeniedException("Seul le propriétaire peut supprimer ce secret");
        }

        secretRepository.delete(targetSecret);
    }
}