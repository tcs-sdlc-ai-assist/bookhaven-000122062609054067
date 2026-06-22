package com.bookhaven.lending.dto;

import java.time.LocalDate;

public record LoanDTO(
        Long id,
        Long copyId,
        Long memberId,
        LocalDate borrowedAt,
        LocalDate dueAt,
        LocalDate returnedAt,
        String status
) {
}
