package com.bookhaven.user.service;

import com.bookhaven.exception.DuplicateEmailException;
import com.bookhaven.exception.NotFoundException;
import com.bookhaven.user.dto.RoleAssignDTO;
import com.bookhaven.user.dto.UserCreateDTO;
import com.bookhaven.user.dto.UserDTO;
import com.bookhaven.user.dto.UserEditDTO;
import com.bookhaven.user.dto.UserStatusDTO;
import com.bookhaven.user.entity.Role;
import com.bookhaven.user.entity.User;
import com.bookhaven.user.entity.UserRole;
import com.bookhaven.user.entity.UserStatus;
import com.bookhaven.user.repository.UserRepository;
import com.bookhaven.user.repository.UserRoleRepository;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           UserRoleRepository userRoleRepository,
                           BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDTO createUser(UserCreateDTO dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new DuplicateEmailException("Email already in use: " + dto.email());
        }

        User user = new User(dto.name(), dto.email(), UserStatus.ACTIVE);

        String rawPassword = (dto.password() == null || dto.password().isBlank())
                ? "changeme"
                : dto.password();
        user.setPassword(passwordEncoder.encode(rawPassword));

        User savedUser = userRepository.save(user);

        List<UserRole> roles = new ArrayList<>();
        for (String roleName : dto.roles()) {
            Role role = Role.valueOf(roleName.toUpperCase());
            UserRole userRole = new UserRole(savedUser, role);
            roles.add(userRole);
        }
        userRoleRepository.saveAll(roles);
        savedUser.getRoles().addAll(roles);

        return toDTO(savedUser);
    }

    @Override
    public UserDTO editUser(Long id, UserEditDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));

        if (!user.getEmail().equals(dto.email()) && userRepository.existsByEmail(dto.email())) {
            throw new DuplicateEmailException("Email already in use: " + dto.email());
        }

        user.setName(dto.name());
        user.setEmail(dto.email());
        User savedUser = userRepository.save(user);

        return toDTO(savedUser);
    }

    @Override
    public UserDTO changeStatus(Long id, UserStatusDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));

        UserStatus newStatus = UserStatus.valueOf(dto.status().toUpperCase());
        user.setStatus(newStatus);
        User savedUser = userRepository.save(user);

        return toDTO(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO getUser(Long id, boolean maskPII) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));

        if (maskPII) {
            List<String> roleNames = user.getRoles().stream()
                    .map(ur -> ur.getRole().name())
                    .toList();
            return new UserDTO(user.getId(), "[MASKED]", "[MASKED]", roleNames, user.getStatus().name());
        }

        return toDTO(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDTO> listUsers() {
        return userRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public UserDTO assignRoles(Long userId, RoleAssignDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + userId));

        userRoleRepository.deleteByUserId(userId);
        user.getRoles().clear();

        List<UserRole> newRoles = new ArrayList<>();
        for (String roleName : dto.roles()) {
            Role role = Role.valueOf(roleName.toUpperCase());
            UserRole userRole = new UserRole(user, role);
            newRoles.add(userRole);
        }
        userRoleRepository.saveAll(newRoles);
        user.getRoles().addAll(newRoles);

        return toDTO(user);
    }

    private UserDTO toDTO(User user) {
        List<String> roleNames = user.getRoles().stream()
                .map(ur -> ur.getRole().name())
                .toList();
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                roleNames,
                user.getStatus().name()
        );
    }
}
