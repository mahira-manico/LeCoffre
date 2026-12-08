package com.lecoffre.project.repository;

import com.lecoffre.project.model.Role;
import com.lecoffre.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String email);
    boolean existByEmail(String email);
    List<Users> findByRole(Role role);
}
