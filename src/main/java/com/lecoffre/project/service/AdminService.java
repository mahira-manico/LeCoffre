package com.lecoffre.project.service;
import com.lecoffre.project.dto.UpdateUsersRole;
import com.lecoffre.project.dto.UserResponse;
import com.lecoffre.project.model.Role;
import com.lecoffre.project.model.Users;
import com.lecoffre.project.repository.UsersRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.session.SessionInformation;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    private final UsersRepository usersRepository;
    private final SessionRegistry sessionRegistry;

    public AdminService(UsersRepository usersRepository, SessionRegistry sessionRegistry) {
        this.usersRepository = usersRepository;
        this.sessionRegistry = sessionRegistry;
    }

    @Transactional
    public UserResponse updateUserToAdmin(Long id, @Valid UpdateUsersRole updateUsersRole, String AdminEmail) {
        Users adminUser=usersRepository.findByEmail(AdminEmail)
                .orElseThrow(()->new RuntimeException("Administrateur introuvable"));

        Users userToUpdate=usersRepository.findById(id)
                .orElseThrow(()->new RuntimeException("Utilisateur introuvable"));

        if(adminUser.getId().equals(userToUpdate.getId())){
            throw new AccessDeniedException("Un ADMIN ne peut pas changer son rôle");
        }


        userToUpdate.setRole(updateUsersRole.role());
        Users savedUser=usersRepository.save(userToUpdate);
        return new UserResponse(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getRole()
        );


    }

    @Transactional
    public void revokeUserSession(Long id, String adminEmail) {
        usersRepository.findByEmail(adminEmail)
                .orElseThrow(()->new RuntimeException("Administrateur introuvable"));

        Users userToRevoke=usersRepository
                .findById(id).orElseThrow(()->new RuntimeException("Utilisateur introuvable"));

        String targetedEmail= userToRevoke.getEmail();

        for (Object principal : sessionRegistry.getAllPrincipals()){
            if(principal instanceof UserDetails userDetails&&userDetails.getUsername().equals(targetedEmail)){
                List<SessionInformation> activeSession=sessionRegistry.getAllSessions(principal, false);

                for(SessionInformation session: activeSession){
                    session.expireNow();
                }
            }
        }
    }

    public List<UserResponse> getAllAdmin(String adminEmail) {
        usersRepository.findByEmail(adminEmail)
                .orElseThrow(()->new RuntimeException("Administrateur introuvable"));

        return usersRepository.findByRole(Role.ADMIN)
                .stream()
                .map(users->new UserResponse(
                        users.getId(),
                        users.getEmail(),
                        users.getRole()
                ))
                .toList();

    }
}
