package com.lecoffre.project.service;
import com.lecoffre.project.dto.AdminUsersDTO;
import com.lecoffre.project.dto.UpdateUsersRoleDTO;
import com.lecoffre.project.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    public UserResponse updateUser(Long id, @Valid UpdateUsersRoleDTO updateUsersRoleDTO) {
    }

    public void revokeUserSession(Long id) {
    }

    public List<AdminUsersDTO> getAllAdmin() {
    }
}
