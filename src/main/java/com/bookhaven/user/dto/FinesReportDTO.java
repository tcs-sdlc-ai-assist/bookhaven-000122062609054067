package com.bookhaven.user.dto;

import com.bookhaven.lending.dto.FineDTO;

import java.util.List;

public record FinesReportDTO(
        List<FineDTO> unpaidFines
) {
}
