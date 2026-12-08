package com.lecoffre.project.controller;
import com.lecoffre.project.dto.AdminUsersDTO;
import com.lecoffre.project.dto.UpdateUsersRoleDTO;
import com.lecoffre.project.dto.UserResponse;
import com.lecoffre.project.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@EnableMethodSecurity
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService=adminService;
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AdminUsersDTO>> getAllAdmin(){
        return ResponseEntity.ok(adminService.getAllAdmin());
    }

    @PatchMapping("users/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateRole(@PathVariable Long id, @Valid @RequestBody UpdateUsersRoleDTO updateUsersRoleDTO){
         UserResponse updated=adminService.updateUser(id, updateUsersRoleDTO);
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/users/{id}/revoke")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> revokeUser(@PathVariable Long id){
        adminService.revokeUserSession(id);
        return ResponseEntity.noContent().build();
    }

}
