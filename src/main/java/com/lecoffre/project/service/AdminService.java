package com.lecoffre.project.service;
import com.lecoffre.project.dto.AdminUsers;
import com.lecoffre.project.dto.UpdateUsersRole;
import com.lecoffre.project.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    public UserResponse updateUser(Long id, @Valid UpdateUsersRole updateUsersRole) {
    }

    public void revokeUserSession(Long id) {
    }

    public List<AdminUsers> getAllAdmin() {
    }
}
