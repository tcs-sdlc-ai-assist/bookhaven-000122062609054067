package com.bookhaven.user.service;

import com.bookhaven.lending.dto.FineDTO;
import com.bookhaven.lending.dto.HoldDTO;
import com.bookhaven.lending.dto.LoanDTO;
import com.bookhaven.lending.service.FineService;
import com.bookhaven.lending.service.HoldService;
import com.bookhaven.lending.service.LoanService;
import com.bookhaven.user.dto.FinesReportDTO;
import com.bookhaven.user.dto.HoldsReportDTO;
import com.bookhaven.user.dto.OverdueReportDTO;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ReportingService {

    private final LoanService loanService;
    private final HoldService holdService;
    private final FineService fineService;

    public ReportingService(LoanService loanService,
                            HoldService holdService,
                            FineService fineService) {
        this.loanService = loanService;
        this.holdService = holdService;
        this.fineService = fineService;
    }

    public OverdueReportDTO getOverdueReport() {
        List<LoanDTO> overdueLoans = loanService.getOverdueLoans();
        return new OverdueReportDTO(overdueLoans);
    }

    public FinesReportDTO getFinesReport() {
        List<FineDTO> unpaidFines = fineService.getUnpaidFines();
        return new FinesReportDTO(unpaidFines);
    }

    public HoldsReportDTO getHoldsReport() {
        List<HoldDTO> activeHolds = holdService.getActiveHolds();
        return new HoldsReportDTO(activeHolds);
    }
}
