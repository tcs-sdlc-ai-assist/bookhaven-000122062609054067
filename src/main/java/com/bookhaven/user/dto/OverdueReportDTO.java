package com.bookhaven.user.dto;

import com.bookhaven.lending.dto.LoanDTO;

import java.util.List;

public record OverdueReportDTO(
        List<LoanDTO> overdueLoans
) {
}
