package com.bookhaven.user.dto;

import com.bookhaven.lending.dto.HoldDTO;

import java.util.List;

public record HoldsReportDTO(
        List<HoldDTO> activeHolds
) {
}
