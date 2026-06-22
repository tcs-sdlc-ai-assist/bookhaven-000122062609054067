package com.bookhaven.user.service;

import com.bookhaven.user.dto.RoleAssignDTO;
import com.bookhaven.user.dto.UserCreateDTO;
import com.bookhaven.user.dto.UserDTO;
import com.bookhaven.user.dto.UserEditDTO;
import com.bookhaven.user.dto.UserStatusDTO;

import java.util.List;

public interface UserService {

    UserDTO createUser(UserCreateDTO dto);

    UserDTO editUser(Long id, UserEditDTO dto);

    UserDTO changeStatus(Long id, UserStatusDTO dto);

    UserDTO getUser(Long id, boolean maskPII);

    List<UserDTO> listUsers();

    UserDTO assignRoles(Long userId, RoleAssignDTO dto);
}
