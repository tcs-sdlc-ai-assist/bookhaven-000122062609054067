package com.bookhaven.lending.dto;

import java.time.Instant;

public record HoldDTO(
        Long id,
        Long bookId,
        Long memberId,
        Instant queuedAt,
        String status
) {
}
