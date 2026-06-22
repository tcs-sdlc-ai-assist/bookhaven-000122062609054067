package com.bookhaven.lending.dto;

public record FineDTO(
        Long id,
        Long loanId,
        int amountMinor,
        boolean paid
) {
}
