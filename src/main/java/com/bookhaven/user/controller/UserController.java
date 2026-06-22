package com.bookhaven.user.controller;

import com.bookhaven.user.dto.RoleAssignDTO;
import com.bookhaven.user.dto.UserCreateDTO;
import com.bookhaven.user.dto.UserDTO;
import com.bookhaven.user.dto.UserEditDTO;
import com.bookhaven.user.dto.UserStatusDTO;
import com.bookhaven.user.service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserCreateDTO dto) {
        UserDTO created = userService.createUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<UserDTO> editUser(@PathVariable Long id,
                                            @Valid @RequestBody UserEditDTO dto) {
        UserDTO updated = userService.editUser(id, dto);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<UserDTO> changeStatus(@PathVariable Long id,
                                                @Valid @RequestBody UserStatusDTO dto) {
        UserDTO updated = userService.changeStatus(id, dto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable Long id) {
        boolean maskPII = !hasStaffRole();
        UserDTO user = userService.getUser(id, maskPII);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<List<UserDTO>> listUsers() {
        List<UserDTO> users = userService.listUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/{id}/roles")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<UserDTO> assignRoles(@PathVariable Long id,
                                               @Valid @RequestBody RoleAssignDTO dto) {
        UserDTO updated = userService.assignRoles(id, dto);
        return ResponseEntity.ok(updated);
    }

    private boolean hasStaffRole() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            return false;
        }
        return authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(authority -> authority.equals("ROLE_STAFF"));
    }
}
