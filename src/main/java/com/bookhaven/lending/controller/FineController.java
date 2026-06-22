package com.bookhaven.lending.controller;

import com.bookhaven.lending.dto.FineDTO;
import com.bookhaven.lending.service.FineService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<List<FineDTO>> getFinesForMember(@PathVariable Long memberId) {
        List<FineDTO> fines = fineService.getFinesForMember(memberId);
        return ResponseEntity.ok(fines);
    }

    @PreAuthorize("hasRole('STAFF')")
    @PatchMapping("/{id}")
    public ResponseEntity<FineDTO> markFineAsPaid(@PathVariable Long id) {
        FineDTO fine = fineService.markFineAsPaid(id);
        return ResponseEntity.ok(fine);
    }
}
