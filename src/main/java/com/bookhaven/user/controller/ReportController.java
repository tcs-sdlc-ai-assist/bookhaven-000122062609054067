package com.bookhaven.user.controller;

import com.bookhaven.user.dto.FinesReportDTO;
import com.bookhaven.user.dto.HoldsReportDTO;
import com.bookhaven.user.dto.OverdueReportDTO;
import com.bookhaven.user.service.ReportingService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportingService reportingService;

    public ReportController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/overdue")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<OverdueReportDTO> getOverdueReport() {
        OverdueReportDTO report = reportingService.getOverdueReport();
        return ResponseEntity.ok(report);
    }

    @GetMapping("/fines")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<FinesReportDTO> getFinesReport() {
        FinesReportDTO report = reportingService.getFinesReport();
        return ResponseEntity.ok(report);
    }

    @GetMapping("/holds")
    @PreAuthorize("hasRole('STAFF')")
    public ResponseEntity<HoldsReportDTO> getHoldsReport() {
        HoldsReportDTO report = reportingService.getHoldsReport();
        return ResponseEntity.ok(report);
    }
}
