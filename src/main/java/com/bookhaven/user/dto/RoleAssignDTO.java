package com.bookhaven.user.dto;

import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record RoleAssignDTO(
        @NotEmpty List<String> roles
) {
}
