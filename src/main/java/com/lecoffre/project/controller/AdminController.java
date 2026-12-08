package com.lecoffre.project.controller;
import com.lecoffre.project.dto.UpdateUsersRole;
import com.lecoffre.project.dto.UserResponse;
import com.lecoffre.project.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Controller of admin users
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService=adminService;
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllAdmin(Authentication authentication){
        return ResponseEntity.ok(adminService.getAllAdmin(authentication.getName()));
    }

    @PatchMapping("users/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateRole(@PathVariable Long id, @Valid @RequestBody UpdateUsersRole updateUsersRole, Authentication authentication){
         UserResponse updated=adminService.updateUserToAdmin(id, updateUsersRole, authentication.getName());
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/users/{id}/revoke")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> revokeUser(@PathVariable Long id, Authentication authentication){
        adminService.revokeUserSession(id, authentication.getName());
        return ResponseEntity.noContent().build();
    }

}
