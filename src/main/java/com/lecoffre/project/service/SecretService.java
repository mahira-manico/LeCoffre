package com.lecoffre.project.service;

import com.lecoffre.project.dto.SecretCreationDTO;
import com.lecoffre.project.dto.SecretCreationRequest;
import com.lecoffre.project.dto.UpdateSecretRequest;
import com.lecoffre.project.model.*;
import com.lecoffre.project.repository.AccessLogRepository;
import com.lecoffre.project.repository.SecretRepository;
import com.lecoffre.project.repository.ShareRepository;
import com.lecoffre.project.repository.UsersRepository;
import jakarta.transaction.Transactional;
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
    public SecretCreationDTO createSecret(SecretCreationRequest request, String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Secret newSecret = new Secret(
                currentUser,
                request.label(),
                request.value()
        );
        Secret savedSecret = secretRepository.save(newSecret);

        return new SecretCreationDTO(
                savedSecret.getId(),
                savedSecret.getUsers(),
                savedSecret.getLabel(),
                savedSecret.getValue()
        );
    }

    public List<SecretCreationDTO> getAllSecretShared(String email) {
        Users currentUser = usersRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        List<Secret> secrets = secretRepository.findByUsers(currentUser);
        List<Secret> sharedSecrets = shareRepository.findByUsers(currentUser)
                .stream()
                .map(Share::getSecret)
                .toList();

        return Stream.concat(secrets.stream(), sharedSecrets.stream())
                .distinct()
                .map(s -> new SecretCreationDTO(
                        s.getId(),
                        s.getUsers(),
                        s.getLabel(),
                        s.getValue()
                ))
                .toList();
    }

    @Transactional
    public SecretCreationDTO getSecretById(Long id, String email) {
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

        return new SecretCreationDTO(
                targetSecret.getId(),
                targetSecret.getUsers(),
                targetSecret.getLabel(),
                targetSecret.getValue()
        );
    }

    @Transactional
    public SecretCreationDTO updateSecret(Long id, UpdateSecretRequest request, String email) {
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

        return new SecretCreationDTO(
                savedSecret.getId(),
                savedSecret.getUsers(),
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