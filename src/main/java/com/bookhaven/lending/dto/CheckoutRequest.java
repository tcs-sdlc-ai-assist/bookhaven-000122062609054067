package com.bookhaven.lending.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CheckoutRequest(
        @NotNull Long copyId,
        @NotNull Long memberId,
        @NotNull @FutureOrPresent LocalDate dueAt
) {
}
