package com.bookhaven.user.repository;

import com.bookhaven.user.entity.Role;
import com.bookhaven.user.entity.UserRole;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    List<UserRole> findByUserId(Long userId);

    boolean existsByUserIdAndRole(Long userId, Role role);

    void deleteByUserId(Long userId);
}
