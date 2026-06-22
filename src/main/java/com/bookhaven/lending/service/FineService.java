package com.bookhaven.lending.service;

import com.bookhaven.lending.dto.FineDTO;

import java.util.List;

public interface FineService {

    List<FineDTO> getFinesForMember(Long memberId);

    FineDTO markFineAsPaid(Long fineId);

    List<FineDTO> getUnpaidFines();
}
