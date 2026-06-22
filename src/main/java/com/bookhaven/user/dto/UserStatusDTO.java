package com.bookhaven.user.dto;

import jakarta.validation.constraints.NotBlank;

public record UserStatusDTO(
        @NotBlank String status
) {
}
