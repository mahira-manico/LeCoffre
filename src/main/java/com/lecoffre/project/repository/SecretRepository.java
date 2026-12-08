package com.lecoffre.project.repository;

import com.lecoffre.project.model.Secret;
import com.lecoffre.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SecretRepository extends JpaRepository<Secret, Long> {
    List<Secret> findByUserId(Users users);
}
