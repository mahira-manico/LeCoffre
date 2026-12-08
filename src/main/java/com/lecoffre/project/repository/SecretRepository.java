package com.lecoffre.project.repository;

import com.lecoffre.project.model.Secret;
import com.lecoffre.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SecretRepository extends JpaRepository<Secret, Long> {
    List<Secret> findByUsers(Users users);
    boolean existByLabel(String label);
    Optional<Secret> findById(Long id);
}
