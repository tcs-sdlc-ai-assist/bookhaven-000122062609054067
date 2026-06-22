package com.bookhaven.lending.dto;

import jakarta.validation.constraints.NotNull;

public record PlaceHoldRequest(
        @NotNull Long bookId,
        @NotNull Long memberId
) {
}
