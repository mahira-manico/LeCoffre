package com.lecoffre.project.repository;

import com.lecoffre.project.model.Secret;
import com.lecoffre.project.model.Share;
import com.lecoffre.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShareRepository extends JpaRepository<Share, Long> {
    boolean existsBySecretAndUsers(Secret secret, Users users);
    List<Share> findByUsers(Users users);
}
