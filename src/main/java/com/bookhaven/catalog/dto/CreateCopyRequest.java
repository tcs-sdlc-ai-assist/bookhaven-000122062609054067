package com.bookhaven.catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateCopyRequest(
        @NotNull Long bookId,
        @NotBlank @Size(max = 32) String barcode
) {
}
